package com.printbind.service.impl;

import com.printbind.model.ProductDetails;
import com.printbind.model.ProductRating;
import com.printbind.model.UserInfo;
import com.printbind.model.response.ProductRatingResponse;
import com.printbind.model.response.UserReviewResponse;
import com.printbind.payload.ProductRatingPayload;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.repository.ProductRatingRepository;
import com.printbind.repository.UserInfoRepository;
import com.printbind.service.ProductRatingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductRatingServiceImpl implements ProductRatingService {

    private final ProductRatingRepository productRatingRepository;
    private final UserInfoRepository userInfoRepository;
    private final ProductDetailsRepository productDetailsRepository;

    public ProductRatingServiceImpl(ProductRatingRepository productRatingRepository,
                                    UserInfoRepository userInfoRepository,
                                    ProductDetailsRepository productDetailsRepository) {
        this.productRatingRepository = productRatingRepository;
        this.userInfoRepository = userInfoRepository;
        this.productDetailsRepository = productDetailsRepository;
    }

    @Override
    public ProductRatingResponse addReview(ProductRatingPayload payload) {

        ProductRating existingReview = productRatingRepository
                .findByUserIdAndProductId(payload.getUserId(), payload.getProductId());

        ProductRating review;

        if (existingReview != null) {
            existingReview.setReview(payload.getReview());
            existingReview.setRating(payload.getRating());
            existingReview.setUpdatedDate(LocalDateTime.now());
            review = existingReview;
        } else {
            review = new ProductRating();
            review.setUserId(payload.getUserId());
            review.setProductId(payload.getProductId());
            review.setReview(payload.getReview());
            review.setRating(payload.getRating());
            review.setCreatedDate(LocalDateTime.now());
            review.setUpdatedDate(LocalDateTime.now());
        }

        ProductRating savedReview = productRatingRepository.save(review);

        // Set user name for response
        UserInfo userInfo = userInfoRepository.findById(savedReview.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String fullName = userInfo.getFirstName() + " " + userInfo.getLastName();

        return ProductRatingResponse.builder()
                .id(savedReview.getId())
                .userId(savedReview.getUserId())
                .productId(savedReview.getProductId())
                .review(savedReview.getReview())
                .rating(savedReview.getRating())
                .createdDate(savedReview.getCreatedDate())
                .updatedDate(savedReview.getUpdatedDate())
                .userName(fullName)
                .build();
    }

    @Override
    public List<ProductRatingResponse> getReviewsByProductId(Long productId) {
        List<ProductRating> reviews = productRatingRepository.findByProductId(productId);

        Map<Long, String> userNames = fetchUserNames(reviews);

        return reviews.stream().map(review -> {
            String userName = userNames.getOrDefault(review.getUserId(), "");
            return ProductRatingResponse.builder()
                    .id(review.getId())
                    .userId(review.getUserId())
                    .productId(review.getProductId())
                    .review(review.getReview())
                    .rating(review.getRating())
                    .createdDate(review.getCreatedDate())
                    .updatedDate(review.getUpdatedDate())
                    .userName(userName)
                    .build();
        }).toList();
    }


    @Override
    public List<UserReviewResponse> getReviewsByUserId(Long userId) {
        List<ProductRating> reviews = productRatingRepository.findByUserId(userId);

        Map<Long, String> userNames = fetchUserNames(reviews);
        Map<Long, ProductDetails> productDetailsMap = fetchProducts(reviews);

        return reviews.stream().map(review -> {
            ProductDetails product = productDetailsMap.get(review.getProductId());
            return new UserReviewResponse(
                    review.getId(),
                    review.getUserId(),
                    review.getProductId(),
                    review.getReview(),
                    review.getRating(),
                    review.getCreatedDate(),
                    review.getUpdatedDate(),
                    userNames.get(review.getUserId()),
                    product != null ? product.getProductName() : null,
                    product != null ? product.getProductMinPrice() : null,
                    product != null ? product.getProductMaxPrice() : null,
                    product != null ? product.getProductImage() : null
            );
        }).toList();
    }

    // ✅ Helper method to fetch user names in bulk
    private Map<Long, String> fetchUserNames(List<ProductRating> reviews) {
        if (reviews == null || reviews.isEmpty()) {
            return Map.of(); // Return an empty map if there are no reviews
        }

        List<Long> userIds = reviews.stream()
                .map(ProductRating::getUserId)
                .filter(id -> id != null) // Ensure no null userId
                .distinct()
                .toList(); // Use .toList() instead of collect(Collectors.toList())

        if (userIds.isEmpty()) {
            return Map.of(); // Return an empty map if no valid user IDs
        }

        Map<Long, String> userNamesMap = new HashMap<>();
        List<UserInfo> users = userInfoRepository.findAllById(userIds);

        for (UserInfo user : users) {
            if (user.getId() != null) {
                String fullName = (user.getFirstName() != null ? user.getFirstName() : "") +
                        (user.getLastName() != null ? " " + user.getLastName() : "");
                userNamesMap.put(user.getId(), fullName.trim());
            }
        }

        return userNamesMap;
    }

    private Map<Long, ProductDetails> fetchProducts(List<ProductRating> reviews) {
        if (reviews == null || reviews.isEmpty()) {
            return Map.of();
        }

        List<Long> productIds = reviews.stream()
                .map(ProductRating::getProductId)
                .filter(id -> id != null)
                .distinct()
                .toList();

        if (productIds.isEmpty()) {
            return Map.of();
        }

        List<ProductDetails> products = productDetailsRepository.findAllById(productIds);
        Map<Long, ProductDetails> productMap = new HashMap<>();
        for (ProductDetails product : products) {
            if (product.getId() != null) {
                productMap.put(product.getId(), product);
            }
        }

        return productMap;
    }
}
