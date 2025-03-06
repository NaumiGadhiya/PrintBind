package com.printbind.model.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductResponse {

    private Long id;
    private String productName;
    private String brandName;
    private BigDecimal productMinPrice;
    private BigDecimal productMaxPrice;
    private String productOtherDetails;
    private String featuresAndBenefits;
    private byte[] productImage;
    private byte[] sizeChart;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
