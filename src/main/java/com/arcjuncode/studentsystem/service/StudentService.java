package com.arcjuncode.studentsystem.service;
import com.arcjuncode.studentsystem.model.Student;
import java.util.List;

public interface StudentService {
    public Student saveStudent(Student student);
    public List<Student> getAllStudents();
}



