package com.example.demo.application.dto.request;

import lombok.Data;

@Data
public class CreateStudentDto {
    private Integer id;
    private String name;
    private String address;
    private String email;
    private String grade;
    private Integer departmentId;
}
