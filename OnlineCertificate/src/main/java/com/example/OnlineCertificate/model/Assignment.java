package com.example.OnlineCertificate.model;

public class Assignment {

    private int assignmentId;
    private String assignmentName;
    private Course course;
    private Lesson lesson;

    public Assignment(int assignmentId, String assignmentName, Course course, Lesson lesson) {
        this.assignmentId = assignmentId;
        this.assignmentName = assignmentName;
        this.course = course;
        this.lesson = lesson;
    }

    public String getAssignmentName() {
        return assignmentName;
    }
}
