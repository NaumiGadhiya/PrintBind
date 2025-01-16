package com.printbind.handler;

import com.printbind.exception.InvalidRequestException;
import com.printbind.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class ExceptionsHandler {


    @ExceptionHandler({InvalidRequestException.class})
    public ErrorResponse handleCustomException(InvalidRequestException e) {
        List<FieldError> errorList = e.getErrors().getFieldErrors();
        return new ErrorResponse(HttpStatus.BAD_REQUEST, e.getMessage(), errorList);
    }
}
