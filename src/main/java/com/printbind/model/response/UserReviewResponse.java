package com.printbind.model.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserReviewResponse {
    private Long id;
    private Long userId;
    private Long productId;
    private String review;
    private Double rating;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private String userName;

    // Product fields
    private String productName;
    private BigDecimal productMinPrice;
    private BigDecimal productMaxPrice;
    private byte[] productImage;
}
