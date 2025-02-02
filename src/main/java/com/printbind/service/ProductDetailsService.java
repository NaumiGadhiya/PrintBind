package com.printbind.service;

import com.printbind.model.ProductDetails;
import com.printbind.payload.CreateProductPayload;

public interface ProductDetailsService {
    ProductDetails createProduct(CreateProductPayload createProductPayload);
}
