package com.example.course_credit_tracker.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "course_id")  // FK to Course
    private Course course;

    private String sub_1;
    private String sub_2;
    private String sub_3;
    private String sub_4;
    private String sub_5;
    private String sub_6;
    private String sub_7;
    private String sub_8;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public String getSub_1() { return sub_1; }
    public void setSub_1(String sub_1) { this.sub_1 = sub_1; }

    public String getSub_2() { return sub_2; }
    public void setSub_2(String sub_2) { this.sub_2 = sub_2; }

    // similarly for sub_3 ... sub_8
}
