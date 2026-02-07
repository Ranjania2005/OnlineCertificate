package com.example.OnlineCertificate.service;

import com.example.OnlineCertificate.model.Enroll;
import java.util.ArrayList;
import java.util.List;

public class EnrollService {

    private List<Enroll> enrollList = new ArrayList<>();

    public void addEnrollment(Enroll enroll) {
        enrollList.add(enroll);
        System.out.println("✅ Student enrolled successfully");
    }

    public void viewEnrollments() {
        if (enrollList.isEmpty()) {
            System.out.println("⚠️ No enrollments found");
            return;
        }

        for (Enroll e : enrollList) {
            System.out.println(
                    "Enroll ID: " + e.getEnrollId() +
                            " | Student: " + e.getStudent().getName() +
                            " | Course: " + e.getCourse().getCourseName() +
                            " | Status: " + e.getStatus()
            );
        }
    }
}
