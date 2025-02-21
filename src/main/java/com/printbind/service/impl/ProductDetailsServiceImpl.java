package com.printbind.service.impl;

import com.printbind.model.ProductDetails;
import com.printbind.payload.CreateProductPayload;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.service.ProductDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductDetailsServiceImpl implements ProductDetailsService {

    private final ProductDetailsRepository productDetailsRepository;

    public ProductDetailsServiceImpl(ProductDetailsRepository productDetailsRepository) {
        this.productDetailsRepository = productDetailsRepository;
    }

    @Override
    public ProductDetails create(CreateProductPayload createProductPayload) {
        ProductDetails productDetails = new ProductDetails();
        BeanUtils.copyProperties(createProductPayload, productDetails);
        return productDetailsRepository.save(productDetails);
    }
}
