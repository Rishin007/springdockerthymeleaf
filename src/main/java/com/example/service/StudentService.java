package com.example.service;

import com.example.entity.Student;

import java.util.List;

public interface StudentService {

    public Student addStudent(Student student);
    public List<Student> findAllStudents();
    public Student findStudentById(Long id);
}
