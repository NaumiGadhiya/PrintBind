package com.printbind.service.impl;

import com.printbind.model.ProductDetails;
import com.printbind.model.mapper.ProductDetailsMapper;
import com.printbind.payload.CreateProductPayload;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.service.ProductDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductDetailsServiceImpl implements ProductDetailsService {

    @Autowired
    private ProductDetailsRepository productDetailsRepository;
    @Autowired
    private ProductDetailsMapper productDetailsMapper;

    @Override
    public ProductDetails createProduct(CreateProductPayload createProductPayload) {

        ProductDetails productDetails = productDetailsMapper.mapPayloadToProductDetails(createProductPayload);
        productDetailsRepository.save(productDetails);

        return productDetails;
    }
}
