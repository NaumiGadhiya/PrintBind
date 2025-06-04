package com.printbind.payload;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ProductRatingPayload {

    @NotNull(message = "User ID must not be null")
    private Long userId;

    @NotNull(message = "Product ID must not be null")
    private Long productId;

    @NotBlank(message = "Review must not be blank")
    private String review;

    @NotNull(message = "Rating must not be null")
    private Double rating;

    private String userName;
}
