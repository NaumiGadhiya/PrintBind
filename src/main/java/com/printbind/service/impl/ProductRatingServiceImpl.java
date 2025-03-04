package com.printbind.service.impl;

import com.printbind.model.ProductRating;
import com.printbind.model.UserInfo;
import com.printbind.repository.OrderRepository;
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
    private final OrderRepository orderRepository;
    private final UserInfoRepository userInfoRepository;

    public ProductRatingServiceImpl(ProductRatingRepository productRatingRepository,
                                    OrderRepository orderRepository,
                                    UserInfoRepository userInfoRepository) {
        this.productRatingRepository = productRatingRepository;
        this.orderRepository = orderRepository;
        this.userInfoRepository = userInfoRepository;
    }

    @Override
    public ProductRating addReview(ProductRating productRating) {
        // ✅ Ensure the user has purchased the product before reviewing
        boolean hasPurchased = orderRepository.existsByUserIdAndProductId(
                productRating.getUserId(), productRating.getProductId());

        if (!hasPurchased) {
            throw new RuntimeException("You can only review a product you have purchased.");
        }

        // ✅ Check if user has already reviewed the product
        ProductRating existingReview = productRatingRepository.findByUserIdAndProductId(
                productRating.getUserId(), productRating.getProductId());

        if (existingReview != null) {
            // ✅ Update existing review instead of adding a new one
            existingReview.setReview(productRating.getReview());
            existingReview.setRating(productRating.getRating());
            existingReview.setUpdatedDate(LocalDateTime.now());
            productRating = existingReview;
        } else {
            // ✅ New review
            productRating.setCreatedDate(LocalDateTime.now());
            productRating.setUpdatedDate(LocalDateTime.now());
        }

        ProductRating savedReview = productRatingRepository.save(productRating);

        // ✅ Fetch and set user name for response
        UserInfo userInfo = userInfoRepository.findById(savedReview.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        savedReview.setUserName(userInfo.getFirstName() + " " + userInfo.getLastName());

        return savedReview;
    }

    @Override
    public List<ProductRating> getReviewsByProductId(Long productId) {
        List<ProductRating> reviews = productRatingRepository.findByProductId(productId);

        // ✅ Fetch all user details in one query to optimize performance
        Map<Long, String> userNames = fetchUserNames(reviews);

        // ✅ Assign fetched names to reviews
        reviews.forEach(review -> review.setUserName(userNames.get(review.getUserId())));

        return reviews;
    }

    @Override
    public List<ProductRating> getReviewsByUserId(Long userId) {
        List<ProductRating> reviews = productRatingRepository.findByUserId(userId);

        // ✅ Fetch user details in bulk
        Map<Long, String> userNames = fetchUserNames(reviews);

        // ✅ Assign fetched names to reviews
        reviews.forEach(review -> review.setUserName(userNames.get(review.getUserId())));

        return reviews;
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
}
