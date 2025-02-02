package com.printbind.model.mapper;

import com.printbind.model.ProductDetails;
import com.printbind.payload.CreateProductPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProductDetailsMapper {
    public ProductDetails mapPayloadToProductDetails(CreateProductPayload createProductPayload) {

        ProductDetails productDetails = new ProductDetails();

        productDetails.setProductTitle(createProductPayload.getProductTitle());
        productDetails.setBrandName(createProductPayload.getBrandName());
        productDetails.setMinPrice(createProductPayload.getMinPrice());
        productDetails.setMaxPrice(createProductPayload.getMaxPrice());
        productDetails.setQuantity(createProductPayload.getQuantity());
        productDetails.setDescription(createProductPayload.getDescription());
        productDetails.setFeatureAndBenefits(createProductPayload.getFeatureAndBenefits());

        return productDetails;
    }
}
