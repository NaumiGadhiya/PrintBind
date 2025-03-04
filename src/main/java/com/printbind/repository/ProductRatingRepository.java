package com.printbind.repository;

import com.printbind.model.ProductRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRatingRepository extends JpaRepository<ProductRating, Long> {

    List<ProductRating> findByProductId(Long productId);

    List<ProductRating> findByUserId(Long userId); // ✅ Fetch reviews by userId

    ProductRating findByUserIdAndProductId(Long userId, Long productId); // ✅ Check for existing review
}
