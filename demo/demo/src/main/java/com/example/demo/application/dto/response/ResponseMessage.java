package com.example.demo.application.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

@Data
public class ResponseMessage implements Serializable {

    private String code;
    private String message;
    private Map<String, Object> data;

    public ResponseMessage(String code, String message) {
        this.code = code;
        this.message = message;
    }

}
