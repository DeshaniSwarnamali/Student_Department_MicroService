package com.example.demo.application.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Setter
@Getter
public class DepartmentDto {
    private String departmentName;
    private List<String> studentNames;

    public DepartmentDto() {}

    public DepartmentDto(String departmentName, List<String> studentNames) {
        this.departmentName = departmentName;
        this.studentNames = studentNames;
    }

}
