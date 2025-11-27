package com.yourssu.model;

public class Student {
    private final Long id;
    private String name;
    private String major;

    public Student(Long id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
    }

    public Student(Student student) {
        this.id = student.id;
        this.name = student.name;
        this.major = student.major;
    }

    public boolean equals(Student student) {
        return this.id.equals(student.id);
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }
}
