package com.arcjuncode.studentsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name="student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String address;

    // 1. Explicit Default Constructor (Required by JPA)
    public Student() {
    }

    // 2. Convenience Constructor (Optional, helpful for testing)
    public Student(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // --- Getters and Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}