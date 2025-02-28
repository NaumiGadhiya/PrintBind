package com.printbind.payload;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class CreateCategoryPayload {

    @NotEmpty(message = "Category name is required")
    private String categoryName;

    private byte[] image;
}
