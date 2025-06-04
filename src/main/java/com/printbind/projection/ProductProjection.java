package com.printbind.projection;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ProductProjection {
    Long getId();

    String getProductName();

    String getBrandName();

    BigDecimal getProductMinPrice();

    BigDecimal getProductMaxPrice();

    String getProductOtherDetails();

    String getFeaturesAndBenefits();

    byte[] getProductImage();

    byte[] getSizeChart();

    LocalDateTime getCreatedDate();

    LocalDateTime getUpdatedDate();

    List<ProductImageProjection> getImages();
}
