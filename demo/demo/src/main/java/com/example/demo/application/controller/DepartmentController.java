package com.example.demo.application.controller;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
@AllArgsConstructor
public class DepartmentController {

    private final com.example.demo.repository.DepartmentRepository departmentRepository;

    public DepartmentController(com.example.demo.repository.DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<String> checkDepartmentExists(@PathVariable Integer id) {
        boolean exists = departmentRepository.existsById(id);
        if (exists) {
            return ResponseEntity.ok("valid department");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
