package com.example.OnlineCertificate.model;

public class Enroll {

    private int enrollId;
    private Student student;
    private Course course;
    private String status;

    public Enroll(int enrollId, Student student, Course course) {
        this.enrollId = enrollId;
        this.student = student;
        this.course = course;
        this.status = "Pending";
    }

    public int getEnrollId() {
        return enrollId;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public String getStatus() {
        return status;
    }
}

