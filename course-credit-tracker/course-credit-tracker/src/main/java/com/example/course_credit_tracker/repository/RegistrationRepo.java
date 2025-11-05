package com.example.course_credit_tracker.repository;

import com.example.course_credit_tracker.entity.Registration;
import com.example.course_credit_tracker.entity.Student;
import com.example.course_credit_tracker.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegistrationRepo extends JpaRepository<Registration, Long> {
    // Optional: get all registrations for a student
    List<Registration> findByStudent(Student student);

    // Optional: get all students registered for a subject
    List<Registration> findBySubject(Subject subject);
}