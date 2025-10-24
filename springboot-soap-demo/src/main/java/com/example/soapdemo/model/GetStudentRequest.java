package com.example.soapdemo.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"id"})
@XmlRootElement(name = "getStudentRequest", namespace = "http://www.example.com/soapdemo/students")
public class GetStudentRequest {
	@XmlElement(namespace = "http://www.example.com/soapdemo/students")
    public int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

    
}