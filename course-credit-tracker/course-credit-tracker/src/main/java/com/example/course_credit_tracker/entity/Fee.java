package com.example.course_credit_tracker.entity;

public class Fee {

    private Long studentId;
    private String name;
    private String course;
    private double paidAmount;
    private double totalAmount;

    // Constructor
    public Fee(Long studentId, String name, String course, double paidAmount, double totalAmount) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.paidAmount = paidAmount;
        this.totalAmount = totalAmount;
    }

    // Getters & Setters
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getPaidAmount() { return paidAmount; }
    public void setPaidAmount(double paidAmount) { this.paidAmount = paidAmount; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
