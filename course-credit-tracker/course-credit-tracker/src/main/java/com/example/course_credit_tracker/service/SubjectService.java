package com.example.course_credit_tracker.service;

import com.example.course_credit_tracker.entity.Subject;
import com.example.course_credit_tracker.entity.Student;
import com.example.course_credit_tracker.entity.Course;
import com.example.course_credit_tracker.repository.SubjectRepo;
import com.example.course_credit_tracker.repository.StudentRepo;
import com.example.course_credit_tracker.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepo subjectRepo;

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private CourseRepo courseRepo;

    public Subject getSubjectsByStudentId(Long studentId) {
        // 1️⃣ Fetch student
        Student student = studentRepo.findById(studentId).orElse(null);
        if (student == null) return null;

        // 2️⃣ Fetch course by name
        String courseName = student.getCourse();
        Course course = courseRepo.findByName(courseName);
        if (course == null) return null;

        // 3️⃣ Fetch subjects by course ID
        return subjectRepo.findByCourse(course);
    }
}
