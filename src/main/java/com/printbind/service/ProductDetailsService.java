package com.printbind.service;

import com.printbind.model.ProductDetails;
import com.printbind.payload.CreateProductPayload;

public interface ProductDetailsService {
    ProductDetails create(CreateProductPayload createProductPayload);

    ProductDetails update(Long id, CreateProductPayload createProductPayload);

    void delete(Long id);

    ProductDetails product(Long id);

    Iterable<ProductDetails> getAllProduct();
}
