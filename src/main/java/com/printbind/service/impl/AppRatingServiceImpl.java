package com.printbind.service.impl;

import com.printbind.model.AppRating;
import com.printbind.model.UserInfo;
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
    public AppRating create(AppRating appRating) {
        UserInfo user = userInfoRepository.findById(appRating.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Optional<AppRating> existingRating = appRatingRepository.findByUserId(appRating.getUserId());

        if (existingRating.isPresent()) {
            AppRating ratingToUpdate = existingRating.get();
            ratingToUpdate.setMessage(appRating.getMessage());
            ratingToUpdate.setStar(appRating.getStar());
            ratingToUpdate.setCreatedDate(LocalDateTime.now()); // Update timestamp
            ratingToUpdate.setUserName(user.getFirstName() + " " + user.getLastName());

            return appRatingRepository.save(ratingToUpdate);
        } else {
            appRating.setCreatedDate(LocalDateTime.now());
            appRating.setUserName(user.getFirstName() + " " + user.getLastName());

            return appRatingRepository.save(appRating);
        }
    }


    @Override
    public List<AppRating> getAll() {
        List<AppRating> ratings = appRatingRepository.findAll();

        for (AppRating rating : ratings) {
            UserInfo user = userInfoRepository.findById(rating.getUserId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
            rating.setUserName(user.getFirstName() + " " + user.getLastName());
        }

        return ratings;
    }

    @Override
    public List<AppRating> getRatingsByStar(Double star) {
        if (star < 1 || star > 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid star rating");
        }

        List<AppRating> ratings = appRatingRepository.findByStar(star);

        for (AppRating rating : ratings) {
            UserInfo user = userInfoRepository.findById(rating.getUserId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
            rating.setUserName(user.getFirstName() + " " + user.getLastName());
        }

        return ratings;
    }
}
