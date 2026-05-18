package org.example.studentmanagement.service.impl;

import org.example.studentmanagement.entity.Student;
import org.example.studentmanagement.service.StudentService;

import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {

    List<Student> students = new ArrayList<>();

    public StudentServiceImpl() {

        students.add(new Student(1L, "Ram", "ram@gmail.com", "MCA"));

        students.add(new Student(2L, "Rahul", "rahul@gmail.com", "BCA"));

    }

    @Override
    public List<Student> getAllStudents() {

        return students;

    }

    @Override
    public void addStudent(Student student) {
        students.add(student);
    }
}