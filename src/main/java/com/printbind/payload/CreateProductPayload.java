package com.printbind.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductPayload {

    private Long id;

    @NotEmpty(message = "Product Title can not be empty.")
    @NotNull(message = "Product Title can not be null.")
    private String productName;

    @NotEmpty(message = "Category Id can not be empty.")
    @NotNull(message = "Category Id can not be null.")
    private Long categoryId;

    private String brandName;

    @NotEmpty(message = "Product Price Id can not be empty.")
    @NotNull(message = "Product Price can not be null.")
    private BigDecimal productPrice;

    private Integer availableStock;

    private String productOtherDetails;

    private String featuresAndBenefits;

    private String contactNo;

    private String email;

    private Double longitude;

    private String productImage; // In case you want to receive image as Base64 string

    private String sizeChart; // In case you want to receive size chart as Base64 string

}
