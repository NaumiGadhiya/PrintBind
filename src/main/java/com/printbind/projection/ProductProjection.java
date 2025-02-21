package com.printbind.projection;

import java.util.Date;

public interface ProductProjection {
    Long getId();

    String getProductTitle();

    String getBrandName();

    Double getMinPrice();

    Double getMaxPrice();

    Integer getQuantity();

    String getDescription();

    String getFeatureAndBenefits();

    Date getCreatedDate();

    Date getLastModifiedDate();
}
