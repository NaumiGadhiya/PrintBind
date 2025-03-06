package com.printbind.repository;

import com.printbind.model.ProductImage;
import com.printbind.model.ProductDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProduct(ProductDetails product);
    List<ProductImage> findByProductId(Long productId);
    void deleteByProductId(Long productId);
}