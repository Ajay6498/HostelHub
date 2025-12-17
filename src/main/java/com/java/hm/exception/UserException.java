package com.java.hm.exception;

import org.springframework.http.HttpStatus;

public class UserException extends RuntimeException {

    private String errorMessage;
    private HttpStatus status;

    public UserException(String errorMessage, HttpStatus status) {
        this.errorMessage = errorMessage;
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }
}