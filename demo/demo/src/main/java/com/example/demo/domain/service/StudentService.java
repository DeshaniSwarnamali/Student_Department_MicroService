package com.example.demo.domain.service;

import com.example.demo.application.dto.request.CreateStudentDto;
import com.example.demo.application.dto.response.DepartmentDto;
import com.example.demo.application.dto.response.GenericResponse;
import com.example.demo.application.dto.response.StudentGeneralDto;
import com.example.demo.domain.entity.Student;
import com.example.demo.domain.entity.Department;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.DepartmentRepository;

import com.example.demo.util.ResponseErrorCode;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    // Get student details by ID
    public ResponseEntity<StudentGeneralDto> getStudent(Integer id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            StudentGeneralDto dto = new StudentGeneralDto();
            dto.setId(student.getId());
            dto.setName(student.getName());
            dto.setEmail(student.getEmail());
            dto.setAddress(student.getAddress());
            dto.setGrade(student.getGrade());
            dto.setDepartmentId(student.getDepartment().getDep_id());
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    public ResponseEntity<?> addStudent(CreateStudentDto createStudentDto) {
        Optional<Department> optionalDepartment = departmentRepository.findById(createStudentDto.getDepartmentId());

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

        // success response
        GenericResponse response = new GenericResponse();
        response.setCode(ResponseErrorCode.SUCCESS_OK.getCode());
        response.setMessage(ResponseErrorCode.SUCCESS_OK.getMsg());
        response.setData(Map.of("student", dto));

        return ResponseEntity.ok(response);
    }


    // Delete student by ID
    public ResponseEntity<String> deleteStudent(Integer id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            studentRepository.deleteById(id);
            return ResponseEntity.ok("Deleted Successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Update student details
    public ResponseEntity<String> updateStudent(Integer id, String newName, String newEmail, String newAddress, String newGrade) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setName(newName);
            student.setEmail(newEmail);
            student.setAddress(newAddress);
            student.setGrade(newGrade);
            studentRepository.save(student);
            return ResponseEntity.ok("Updated Successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Get department name by student ID

    public ResponseEntity<DepartmentDto> getDepartmentNameByStudentId(Integer studentId) {
        Optional<Student> optionalStudent = studentRepository.findById(studentId);

        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();

            if (student.getDepartment() != null) {
                DepartmentDto dto = new DepartmentDto();
                dto.setDepartmentName(student.getDepartment().getName());
                return ResponseEntity.ok(dto);
            } else {
                return ResponseEntity.badRequest().body(
                        new DepartmentDto("No department assigned to student", null)
                );
            }

        } else {
            return ResponseEntity.notFound().build();
        }
    }


    // Get list of student names by department ID
        public ResponseEntity<DepartmentDto> getStudentNamesByDepartmentId(Integer departmentId) {
            Optional<Department> optionalDepartment = departmentRepository.findById(departmentId);

            if (optionalDepartment.isPresent()) {
                Department department = optionalDepartment.get();
                List<Student> students = studentRepository.findByDepartment(department);

                List<String> studentNames = new ArrayList<>();
                for (Student student : students) {
                    studentNames.add(student.getName());
                }

                DepartmentDto dto = new DepartmentDto();
                dto.setDepartmentName(department.getName());
                dto.setStudentNames(studentNames);

                return ResponseEntity.ok(dto);
            } else {
                return ResponseEntity.notFound().build();
            }
        }
}
