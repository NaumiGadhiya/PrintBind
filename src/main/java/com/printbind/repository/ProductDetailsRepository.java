package com.printbind.repository;

import com.printbind.model.ProductDetails;
import com.printbind.model.CategoryDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.List;

public interface ProductDetailsRepository extends JpaRepository<ProductDetails, Long> {

    // Corrected query to find by category details
    List<ProductDetails> findByCategory(CategoryDetails category);

    @Query("SELECT p FROM ProductDetails p WHERE p.id = :productId AND p.category.id = :categoryId")
    Optional<ProductDetails> findByIdAndCategoryId(Long productId, Long categoryId);
}
