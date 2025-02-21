package com.printbind.model.error;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomError {

    private String code;
    private String message;
    private String detail;
}
