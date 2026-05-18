package org.example.studentmanagement.controller;

import org.example.studentmanagement.service.impl.StudentServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.studentmanagement.entity.Student;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
public class StudentController {
    StudentServiceImpl studentService = new StudentServiceImpl();

    @GetMapping("/students")
    public List<Student> getStudent(){
        return studentService.getAllStudents();
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return "add student successfully";
    }
}
