package com.example.demo.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidationException extends RuntimeException{

    private String code;
    private String message;

    public ValidationException(String message){
        super(message);
    }

    public ValidationException(String code, String message){
        super(message);
        this.code = code;
        this.message = message;
    }
}
