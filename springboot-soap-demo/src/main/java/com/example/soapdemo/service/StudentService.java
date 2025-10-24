package com.example.soapdemo.service;

import com.example.soapdemo.model.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public Student getStudentById(int id) {
        Student s = new Student();
        s.setId(id);
        s.setName("Madhu");
        s.setGrade("A");
        return s;
    }
}