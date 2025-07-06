package com.printbind.projection;

import com.printbind.model.response.ProductResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface CategoryWithProductsProjection {

    Long getId();

    String getCategoryName();

    byte[] getImage();

    Integer getItemCount();

    LocalDateTime getCreatedDate();

    LocalDateTime getUpdatedDate();

    List<ProductResponse> getProductlist();
}
