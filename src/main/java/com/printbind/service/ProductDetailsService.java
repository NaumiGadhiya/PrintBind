package com.printbind.service;

import com.printbind.model.ProductDetails;
import com.printbind.model.product.CategoryProductResponse;
import com.printbind.payload.CreateProductPayload;

public interface ProductDetailsService {
    CategoryProductResponse create(Long categoryId,ProductDetails productDetailsHolder);

    CategoryProductResponse update(Long categoryId, Long productId,ProductDetails productDetailsHolder);

    CategoryProductResponse getAllProducts(Long categoryId);

    CategoryProductResponse getProduct(Long categoryId, Long productId);

    void delete(Long categoryId, Long productId);

    CategoryProductResponse filteredProduct(Long categoryId, Long productId, String query);
}
