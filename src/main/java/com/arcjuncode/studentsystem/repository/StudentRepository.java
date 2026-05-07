package com.arcjuncode.studentsystem.repository;

import com.arcjuncode.studentsystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // No code needed! JpaRepository handles save, delete, and find all.
}