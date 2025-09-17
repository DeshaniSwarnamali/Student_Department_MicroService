package com.example.demo.application.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

@Data
public class GenericResponse implements Serializable {

    private String code;
    private String message;
    private Map<Object,Object> data;
}
