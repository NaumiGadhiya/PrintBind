package com.printbind.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class ProductRatingResponse {

    private Long id;
    private Long userId;
    private Long productId;
    private String review;
    private Double rating;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private String userName;
}
