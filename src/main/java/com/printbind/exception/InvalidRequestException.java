package com.printbind.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.Errors;

public class InvalidRequestException extends RuntimeException {
    private Errors errors;
    private HttpStatus httpStatus;

    public InvalidRequestException(String message, Errors errors, HttpStatus httpStatus) {
        super(message);
        this.errors = errors;
        this.httpStatus = httpStatus;
    }

    public InvalidRequestException(String message, Errors errors) {
        this(message, errors, HttpStatus.BAD_REQUEST);
    }

    public InvalidRequestException(String message) {
        this(message, (Errors)null, HttpStatus.BAD_REQUEST);
    }

    public InvalidRequestException(String message, HttpStatus httpStatus) {
        this(message, (Errors)null, httpStatus);
    }

    public Errors getErrors() {
        return this.errors;
    }

    public HttpStatus getHttpStatus() {
        return this.httpStatus;
    }
}
