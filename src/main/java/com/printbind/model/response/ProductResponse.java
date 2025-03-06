package com.printbind.model.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

// @Data
// public class ProductResponse {
//     private Long id;
//     private String productName;
//     private String brandName;
//     private BigDecimal productMinPrice;
//     private BigDecimal productMaxPrice;
//     private String productOtherDetails;
//     private String featuresAndBenefits;
//     private byte[] productImage; // for old image
//     private byte[] sizeChart;
//     private List<ProductImageResponse> images;
//     private LocalDateTime createdDate;
//     private LocalDateTime updatedDate;
// }


// Update your existing ProductResponse class to include a list of images
@Data
public class ProductResponse {
    // Your existing fields...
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
    
    // Add this field
    private List<ProductImageResponse> images;
 
    
    // Your existing getters and setters...
}