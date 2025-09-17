package com.example.demo.domain.service;

import com.example.demo.application.dto.request.CreateStudentDto;
import com.example.demo.application.dto.response.GenericResponse;
import com.example.demo.application.dto.response.StudentGeneralDto;
import com.example.demo.domain.entity.Department;
import com.example.demo.domain.entity.Student;
import com.example.demo.exception.ValidationException;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.util.ResponseErrorCode;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static com.example.demo.util.ObjectMapDefKey.STUDENT_KEY;

@Service
@AllArgsConstructor
public class StudentSvcImpl implements StudentSvc{

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public GenericResponse addStudent(CreateStudentDto createStudentDto) {
        GenericResponse response = new GenericResponse();

        Optional<Department> optionalDepartment = departmentRepository.findById(createStudentDto.getDepartmentId());

        if (optionalDepartment.isEmpty()) {
            throw new ValidationException(ResponseErrorCode.BAD_REQUEST_INVALID_DEPARTMENT.getCode(),
                    ResponseErrorCode.BAD_REQUEST_INVALID_DEPARTMENT.getMsg());
        }

        String email = createStudentDto.getEmail();
        if (email == null ||  !email.contains("@")) {
            throw new ValidationException(ResponseErrorCode.BAD_REQUEST_INVALID_EMAIL.getCode(),
                    ResponseErrorCode.BAD_REQUEST_INVALID_EMAIL.getMsg());
        }


        Student student = new Student();
        student.setName(createStudentDto.getName());
        student.setAddress(createStudentDto.getAddress());
        student.setEmail(createStudentDto.getEmail());
        student.setGrade(createStudentDto.getGrade());
        student.setDepartment(optionalDepartment.get());

        Student savedStudent = studentRepository.save(student);

        StudentGeneralDto dto = new StudentGeneralDto();
        dto.setId(savedStudent.getId());
        dto.setName(savedStudent.getName());
        dto.setEmail(savedStudent.getEmail());
        dto.setAddress(savedStudent.getAddress());
        dto.setGrade(savedStudent.getGrade());
        dto.setDepartmentId(savedStudent.getDepartment().getDep_id());

        response.setCode(ResponseErrorCode.SUCCESS_OK.getCode());
        response.setMessage(ResponseErrorCode.SUCCESS_OK.getMsg());

        Map<Object,Object> dataMap = new HashMap<>();
        dataMap.put(STUDENT_KEY, dto);
        response.setData(dataMap);

        return response;
    }
}
