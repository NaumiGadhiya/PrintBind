package com.printbind.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductPayload {

    @NotEmpty(message = "Product Title can not be empty.")
    @NotNull(message = "Product Title can not be null.")
    private String productTitle;

    @NotEmpty(message = "Brand name can not be empty.")
    @NotNull(message = "Brand name can not be null.")
    private String brandName;

    @NotEmpty(message = "Minimun price can not be empty.")
    @NotNull(message = "Minimun price can not be null.")
    private double minPrice;

    @NotEmpty(message = "Maximun price can not be empty.")
    @NotNull(message = "Maximun price can not be null.")
    private double maxPrice;

    @NotEmpty(message = "Product quantity can not be empty.")
    @NotNull(message = "Product quantity can not be null.")
    private int quantity;

    private String description;

    private String featureAndBenefits;

//    @Column(name = "sub_product_id")
//    private long mainProductId;

}
