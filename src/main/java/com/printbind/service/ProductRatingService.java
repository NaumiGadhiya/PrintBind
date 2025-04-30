package com.printbind.service;

import com.printbind.model.ProductRating;
import com.printbind.model.response.UserReviewResponse;

import java.util.List;

public interface ProductRatingService {

    ProductRating addReview(ProductRating productRating);

    List<ProductRating> getReviewsByProductId(Long productId);

    List<UserReviewResponse> getReviewsByUserId(Long userId);
}
