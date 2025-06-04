package com.printbind.model.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AppRatingResponse {

    private Long id;
    private Long userId;
    private String message;
    private Double star;
    private LocalDateTime createdDate;
    private String userName;
}
