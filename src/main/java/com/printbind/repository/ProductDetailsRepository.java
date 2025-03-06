package com.printbind.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.printbind.model.CategoryDetails;
import com.printbind.model.ProductDetails;

@Repository
public interface ProductDetailsRepository extends JpaRepository<ProductDetails, Long> {

    List<ProductDetails> findByCategory(CategoryDetails category);

    @Query("SELECT p FROM ProductDetails p WHERE p.id = :productId AND p.category.id = :categoryId")
    Optional<ProductDetails> findByIdAndCategoryId(Long productId, Long categoryId);

    // Add this method to fetch product with images eagerly
    @EntityGraph(attributePaths = {"images"})
    Optional<ProductDetails> findById(Long id);
}
