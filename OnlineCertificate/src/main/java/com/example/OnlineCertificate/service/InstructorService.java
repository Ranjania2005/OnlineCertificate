package com.example.OnlineCertificate.service;


import com.example.OnlineCertificate.model.Instructor;
import java.util.ArrayList;
import java.util.List;


public class InstructorService {
    private ArrayList<Instructor> instructors = new ArrayList<>();

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
        System.out.println("✅ Instructor added");
    }

    public void viewInstructors() {
        if (instructors.isEmpty()) {
            System.out.println("No instructors available");
            return;
        }
        for (Instructor i : instructors) {
            System.out.println(i);
        }
    }
}
