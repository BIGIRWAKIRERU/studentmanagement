package com.arcjuncode.studentsystem.controller;

import com.arcjuncode.studentsystem.model.Student;
import com.arcjuncode.studentsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
// ADD THIS LINE BELOW:
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/test")
    public String test() {
        return "Hello";
    }

    @PostMapping("/add")
    public Student add(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @GetMapping("/getAll")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}