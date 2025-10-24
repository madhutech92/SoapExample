package com.example.soapdemo.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"student"})
@XmlRootElement(name = "getStudentResponse", namespace = "http://www.example.com/soapdemo/students")
public class GetStudentResponse {
    private Student student;

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

}