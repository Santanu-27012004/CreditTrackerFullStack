package com.example.course_credit_tracker.controller;

import com.example.course_credit_tracker.entity.Subject;
import com.example.course_credit_tracker.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "http://localhost:4200")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    // Get subjects by student ID
    @GetMapping("/student/{id}")
    public ResponseEntity<Subject> getSubjectsByStudent(@PathVariable Long id) {
        Subject subjects = subjectService.getSubjectsByStudentId(id);
        if (subjects != null) {
            return ResponseEntity.ok(subjects);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
