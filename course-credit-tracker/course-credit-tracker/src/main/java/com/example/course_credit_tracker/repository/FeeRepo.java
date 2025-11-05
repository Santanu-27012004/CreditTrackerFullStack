package com.example.course_credit_tracker.repository;

import com.example.course_credit_tracker.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeeRepo extends JpaRepository<Student, Long> {
    // No extra methods needed for now
}
