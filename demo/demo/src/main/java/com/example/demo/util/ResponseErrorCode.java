package com.example.demo.util;

public enum ResponseErrorCode {
    BAD_REQUEST_INVALID_DEPARTMENT("400","invalid department"),
    SUCCESS_OK("200","Success"),
    BAD_REQUEST_INVALID_EMAIL("400", "Invalid email format"),
    BAD_REQUEST_INVALID_NAME("400", "Name cannot be empty");

    private final String code;
    private final String msg;

    ResponseErrorCode(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public String getCode(){
        return code;
    }
    public String getMsg(){
        return msg;
    }
}
