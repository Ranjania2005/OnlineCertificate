package com.example.OnlineCertificate.model;

public class Payment {

    private int paymentId;
    private Enroll enroll;
    private String paymentMethod;
    private String paymentDate;
    private String status;

    public Payment(int paymentId, Enroll enroll, String paymentMethod, String paymentDate) {
        this.paymentId = paymentId;
        this.enroll = enroll;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.status = "Success";
    }
}
