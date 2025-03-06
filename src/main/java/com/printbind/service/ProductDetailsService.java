package com.printbind.service;

import com.printbind.model.ProductDetails;
import com.printbind.model.ProductImage;
import com.printbind.model.response.CategoryProductResponse;

import java.util.List;

public interface ProductDetailsService {
    CategoryProductResponse create(Long categoryId, ProductDetails productDetailsHolder);
    CategoryProductResponse createWithImages(Long categoryId, ProductDetails productDetailsHolder, List<ProductImage> images);
    CategoryProductResponse update(Long categoryId, Long productId, ProductDetails existingProduct);
    CategoryProductResponse updateWithImages(Long categoryId, Long productId, ProductDetails existingProduct, List<ProductImage> newImages, Long primaryImageId);
    CategoryProductResponse getAllProducts(Long categoryId);
    CategoryProductResponse getProduct(Long categoryId, Long productId);
    void delete(Long categoryId, Long productId);
    CategoryProductResponse filteredProduct(Long categoryId, Long productId, String query);
}