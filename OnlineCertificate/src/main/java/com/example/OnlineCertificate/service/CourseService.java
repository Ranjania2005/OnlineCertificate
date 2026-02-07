package com.example.OnlineCertificate.service;

import com.example.OnlineCertificate.model.Course;
import java.util.ArrayList;
import java.util.List;


public class CourseService {
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
        System.out.println("✅ Course added");
    }

    public void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available");
            return;
        }
        for (Course c : courses) {
            System.out.println(c);
        }
    }
}
