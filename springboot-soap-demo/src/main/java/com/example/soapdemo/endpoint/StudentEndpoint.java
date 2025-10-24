package com.example.soapdemo.endpoint;

import com.example.soapdemo.model.*;
import com.example.soapdemo.service.StudentService;
import org.springframework.ws.server.endpoint.annotation.*;

@Endpoint
public class StudentEndpoint {
    private static final String NAMESPACE_URI = "http://www.example.com/soapdemo/students";
    private final StudentService studentService;

    public StudentEndpoint(StudentService studentService) {
        this.studentService = studentService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getStudentRequest")
    @ResponsePayload
    public GetStudentResponse getStudent(@RequestPayload GetStudentRequest request) {
        GetStudentResponse response = new GetStudentResponse();
        response.setStudent(studentService.getStudentById(request.getId()));
        return response;
    }
}