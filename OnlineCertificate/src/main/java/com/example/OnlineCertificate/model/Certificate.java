package com.example.OnlineCertificate.model;

public class Certificate {

    private int certificateId;
    private Course course;
    private String issueDate;

    public Certificate(int certificateId, Course course, String issueDate) {
        this.certificateId = certificateId;
        this.course = course;
        this.issueDate = issueDate;
    }

    public void printCertificate() {
        System.out.println("Certificate issued on " + issueDate);
    }
}

