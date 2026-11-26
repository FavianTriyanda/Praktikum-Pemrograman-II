package com.example.module06;

public class Student {
    private int id;
    private String name;
    private String studentId;

    public Student(String studentId, String name, int id) {
        this.studentId = studentId;
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
}
