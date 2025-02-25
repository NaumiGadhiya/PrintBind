package com.printbind.service.impl;

import com.printbind.model.ProductDetails;
import com.printbind.payload.CreateProductPayload;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.service.ProductDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductDetailsServiceImpl implements ProductDetailsService {

    private static final Logger log = LoggerFactory.getLogger(ProductDetailsServiceImpl.class);
    private final ProductDetailsRepository productDetailsRepository;

    public ProductDetailsServiceImpl(ProductDetailsRepository productDetailsRepository) {
        this.productDetailsRepository = productDetailsRepository;
    }

    @Override
    public ProductDetails product(Long id) {
        return productDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    @Override
    public Iterable<ProductDetails> getAllProduct() {
        return productDetailsRepository.findAll();
    }

    @Override
    public ProductDetails create(CreateProductPayload createProductPayload) {
        ProductDetails productDetails = new ProductDetails();
        BeanUtils.copyProperties(createProductPayload, productDetails);
        return productDetailsRepository.save(productDetails);
    }

    @Override
    public ProductDetails update(Long id, CreateProductPayload createProductPayload) {
        ProductDetails existingProduct = productDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        BeanUtils.copyProperties(createProductPayload, existingProduct, "id", "createdDate");

        return productDetailsRepository.save(existingProduct);
    }

    @Override
    public void delete(Long id) {
        ProductDetails existingProduct = productDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        productDetailsRepository.delete(existingProduct);
    }
}
