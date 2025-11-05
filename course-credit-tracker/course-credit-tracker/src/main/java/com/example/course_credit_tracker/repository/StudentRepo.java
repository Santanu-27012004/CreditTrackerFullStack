package com.example.course_credit_tracker.repository;


import com.example.course_credit_tracker.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long> {
    Optional<Student> findByEmailAndPassword(String email, String password);
}