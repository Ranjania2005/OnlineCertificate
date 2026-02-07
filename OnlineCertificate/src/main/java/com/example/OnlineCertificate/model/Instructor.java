package com.example.OnlineCertificate.model;

public class Instructor {
    private int instructorId;
    private String name;
    private String department;

    public Instructor(int instructorId, String name, String department) {
        this.instructorId = instructorId;
        this.name = name;
        this.department = department;
    }

    public int getInstructorId() {
        return instructorId;
    }

    @Override
    public String toString() {
        return instructorId + " | " + name + " | " + department;
    }
}
