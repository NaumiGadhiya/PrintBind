package com.printbind.model.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductResponse {

    private Long id;
    private String productName;
    private String brandName;
    private BigDecimal productPrice;
    private Integer availableStock;
    private String productOtherDetails;
    private String featuresAndBenefits;
    private byte[] productImage;
    private byte[] sizeChart;
    private String contactNo;
    private String email;
    private Double longitude;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
