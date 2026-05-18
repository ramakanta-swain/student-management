package org.example.studentmanagement.entity;

public class Student {

    private Long id;
    private String name;
    private String email;
    private String course;


    public Student(Long id, String name, String email, String course){
        this.id = id;
        this.name = name;
        this.course= course;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getEmail() {
        return email;
    }
}

