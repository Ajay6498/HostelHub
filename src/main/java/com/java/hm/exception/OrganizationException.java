package com.java.hm.exception;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class OrganizationException extends RuntimeException {

    public String errorMessage;
    public HttpStatus httpstatus;

    @Override    //  Parrent class method RuntimeException vali 
    public String getMessage() {
        return super.getMessage();
    }

}
