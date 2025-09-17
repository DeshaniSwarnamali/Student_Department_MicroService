package com.example.demo.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer dep_id;

    private String name;

    @OneToMany(mappedBy = "department")
    private Set<Student> students;



}
