package com.example.demo.application.controller;

import com.example.demo.application.dto.request.CreateStudentDto;
import com.example.demo.application.dto.response.DepartmentDto;
import com.example.demo.application.dto.response.GenericResponse;
import com.example.demo.application.dto.response.StudentGeneralDto;
import com.example.demo.domain.service.StudentService;
import com.example.demo.domain.service.StudentSvc;
import com.example.demo.exception.ValidationException;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/student")
@AllArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final StudentSvc studentSvc;

    @GetMapping("/getStudent/{id}")
    public ResponseEntity<StudentGeneralDto> getStudent(@PathVariable Integer id) {
        return studentService.getStudent(id);
    }

    @PostMapping("/addStudent")
    public ResponseEntity<?> createStudent(@RequestBody CreateStudentDto createStudentDto) {
        return studentService.addStudent(createStudentDto);
    }

    @PostMapping("/v2/addStudent")
    public ResponseEntity<?> createStudent2(@RequestBody CreateStudentDto createStudentDto) {
        GenericResponse resp = null;
        try {
            resp = studentSvc.addStudent(createStudentDto);
            return ResponseEntity.ok(resp);
        } catch (ValidationException ex) {
            resp = new GenericResponse();
            resp.setCode(ex.getCode());
            resp.setMessage(ex.getMessage());
            return ResponseEntity.badRequest().body(resp);
        } catch (Exception e) {
            System.out.println("Exception occurs -> " + e.getMessage());
            return ResponseEntity.internalServerError().body("Error");
        }
    }


    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {
        return studentService.deleteStudent(id);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable Integer id,
                                                @RequestParam String newName,
                                                @RequestParam String newEmail,
                                                @RequestParam String newGrade,
                                                @RequestParam String newAddress) {
        return studentService.updateStudent(id, newName, newEmail, newAddress, newGrade);
    }

    @GetMapping("/getDepartmentNameByStudentId/{studentId}")
    public ResponseEntity<DepartmentDto> getDepartmentNameByStudentId(@PathVariable Integer studentId) {
        return studentService.getDepartmentNameByStudentId(studentId);
    }

    @GetMapping("/getStudentNamesByDepartmentId/{departmentId}")
    public ResponseEntity<DepartmentDto> getStudentNamesByDepartmentId(@PathVariable Integer departmentId) {
        return studentService.getStudentNamesByDepartmentId(departmentId);
    }

}
