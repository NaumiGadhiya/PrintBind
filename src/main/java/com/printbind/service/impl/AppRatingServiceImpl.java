package com.printbind.service.impl;

import com.printbind.model.AppRating;
import com.printbind.model.UserInfo;
import com.printbind.model.response.AppRatingResponse;
import com.printbind.payload.AppRatingPayload;
import com.printbind.repository.AppRatingRepository;
import com.printbind.repository.UserInfoRepository;
import com.printbind.service.AppRatingService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AppRatingServiceImpl implements AppRatingService {

    private final AppRatingRepository appRatingRepository;
    private final UserInfoRepository userInfoRepository;

    public AppRatingServiceImpl(AppRatingRepository appRatingRepository, UserInfoRepository userInfoRepository) {
        this.appRatingRepository = appRatingRepository;
        this.userInfoRepository = userInfoRepository;
    }

    @Override
    public AppRatingResponse create(AppRatingPayload payload) {
        UserInfo user = userInfoRepository.findById(payload.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Optional<AppRating> existingRating = appRatingRepository.findByUserId(payload.getUserId());

        AppRating rating;
        if (existingRating.isPresent()) {
            rating = existingRating.get();
            rating.setMessage(payload.getMessage());
            rating.setStar(payload.getStar());
            rating.setCreatedDate(LocalDateTime.now());
        } else {
            rating = AppRating.builder()
                    .userId(payload.getUserId())
                    .message(payload.getMessage())
                    .star(payload.getStar())
                    .createdDate(LocalDateTime.now())
                    .build();
        }

        rating.setUserName(user.getFirstName() + " " + user.getLastName());

        AppRating saved = appRatingRepository.save(rating);
        return mapToResponse(saved);
    }

    @Override
    public List<AppRatingResponse> getAll() {
        List<AppRating> ratings = appRatingRepository.findAll();

        return ratings.stream().map(rating -> {
            UserInfo user = userInfoRepository.findById(rating.getUserId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

            rating.setUserName(user.getFirstName() + " " + user.getLastName());

            return mapToResponse(rating);
        }).toList();
    }

    @Override
    public List<AppRatingResponse> getRatingsByStar(Double star) {
        if (star < 1 || star > 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid star rating");
        }

        List<AppRating> ratings = appRatingRepository.findByStar(star);

        return ratings.stream().map(rating -> {
            UserInfo user = userInfoRepository.findById(rating.getUserId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

            rating.setUserName(user.getFirstName() + " " + user.getLastName());

            return mapToResponse(rating);
        }).toList();
    }

    private AppRatingResponse mapToResponse(AppRating rating) {
        return AppRatingResponse.builder()
                .id(rating.getId())
                .userId(rating.getUserId())
                .message(rating.getMessage())
                .star(rating.getStar())
                .createdDate(rating.getCreatedDate())
                .userName(rating.getUserName())
                .build();
    }
}
