package com.example.demo.domain.service;

import com.example.demo.application.dto.request.CreateStudentDto;
import com.example.demo.application.dto.response.GenericResponse;

public interface StudentSvc {

    GenericResponse addStudent(CreateStudentDto createStudentDto);
}
