package com.printbind.controller;

import com.printbind.model.response.GlobalResponse;
import com.printbind.model.response.ProductRatingResponse;
import com.printbind.model.response.UserReviewResponse;
import com.printbind.payload.ProductRatingPayload;
import com.printbind.service.ProductRatingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ProductRatingController extends BaseController {

    private final ProductRatingService productRatingService;

    public ProductRatingController(ProductRatingService productRatingService) {
        this.productRatingService = productRatingService;
    }

    @PostMapping
    public ResponseEntity<GlobalResponse> addReview(@RequestBody ProductRatingPayload productRating) {
        ProductRatingResponse savedReview = productRatingService.addReview(productRating);
        return ok(savedReview, "Review added successfully.");
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<GlobalResponse> getReviewsByProductId(@PathVariable Long productId) {
        List<ProductRatingResponse> reviews = productRatingService.getReviewsByProductId(productId);
        return ok(reviews, "Reviews fetched successfully.");
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<GlobalResponse> getReviewsByUserId(@PathVariable Long userId) {
        List<UserReviewResponse> reviews = productRatingService.getReviewsByUserId(userId);
        return ok(reviews, "User reviews fetched successfully.");
    }
}
