package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.demo.model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {

    List<Student> students = new ArrayList<>();

    @GetMapping
    public List<Student> getAll() {
        return students;
    }

    @PostMapping
    public String addStudent(@RequestBody Student s) {
        students.add(s);
        return "Student Added";
    }
}