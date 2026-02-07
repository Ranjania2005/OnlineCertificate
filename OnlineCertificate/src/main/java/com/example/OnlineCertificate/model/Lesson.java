package com.example.OnlineCertificate.model;

public class Lesson {

    private int lessonId;
    private String lessonName;
    private Course course;

    public Lesson(int lessonId, String lessonName, Course course) {
        this.lessonId = lessonId;
        this.lessonName = lessonName;
        this.course = course;
    }

    public String getLessonName() {
        return lessonName;
    }
}

