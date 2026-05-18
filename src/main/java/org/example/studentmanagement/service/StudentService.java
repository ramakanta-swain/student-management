package org.example.studentmanagement.service;

import org.example.studentmanagement.entity.Student;
import java.util.List;

public interface StudentService {

//    void addStudent();
    List<Student> getAllStudents();
    void addStudent(Student student);
}
