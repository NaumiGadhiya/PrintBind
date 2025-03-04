package com.printbind.service;

import com.printbind.model.ProductRating;
import java.util.List;

public interface ProductRatingService {

    ProductRating addReview(ProductRating productRating);

    List<ProductRating> getReviewsByProductId(Long productId);

    List<ProductRating> getReviewsByUserId(Long userId);
}
