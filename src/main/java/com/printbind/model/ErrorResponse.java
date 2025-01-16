package com.printbind.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private String code;
    private String message;
    private List<FieldError> errorsList;

    public ErrorResponse(HttpStatus code, String message, List<FieldError> errorsList) {
        this.code = String.valueOf(code);
        this.message = message;
        this.errorsList = errorsList;
    }

}
