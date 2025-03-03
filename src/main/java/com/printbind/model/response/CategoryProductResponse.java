package com.printbind.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CategoryProductResponse {

    private Long id;
    private String categoryName;
    private byte[] image;
    private Integer itemCount;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private List<ProductResponse> productlist;
}
