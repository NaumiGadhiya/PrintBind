package com.printbind.projection;

import java.math.BigDecimal;
import java.util.Date;

public interface ProductProjection {
    Long getProductId();

    String getProductName();

    String getBrandName();

    BigDecimal getProductPrice();

    Integer getAvailableStock();

    String getProductOtherDetails();

    String getFeaturesAndBenefits();

    byte[] getProductImage();

    byte[] getSizeChart();

    String getContactNo();

    String getEmail();

    Double getLongitude();

    Date getCreatedDate();

    Date getUpdatedDate();
}
