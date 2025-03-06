package com.printbind.model.response;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

// @Data
// public class ProductImageResponse {
//     private Long id;
//     private byte[] imageData;
//     private String imageName;
//     private String imageType;
//     private boolean isPrimary;
// }

@Data
@Getter
@Setter
public class ProductImageResponse {
    private Long id;
    private byte[] imageData;
    private String imageName;
    private String imageType;
    private boolean isPrimary;
}