package com.example.course_credit_tracker.repository;

import com.example.course_credit_tracker.entity.Subject;
import com.example.course_credit_tracker.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectRepo extends JpaRepository<Subject, Long> {
    Subject findByCourse(Course course);
}
