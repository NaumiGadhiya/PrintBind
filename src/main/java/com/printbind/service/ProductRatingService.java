package com.printbind.service;

import com.printbind.model.ProductRating;
import com.printbind.model.response.ProductRatingResponse;
import com.printbind.model.response.UserReviewResponse;
import com.printbind.payload.ProductRatingPayload;

import java.util.List;

public interface ProductRatingService {

    ProductRatingResponse addReview(ProductRatingPayload productRating);

    List<ProductRatingResponse> getReviewsByProductId(Long productId);

    List<UserReviewResponse> getReviewsByUserId(Long userId);
}
