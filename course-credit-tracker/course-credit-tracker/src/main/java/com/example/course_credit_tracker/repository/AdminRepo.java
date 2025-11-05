package com.example.course_credit_tracker.repository;

import com.example.course_credit_tracker.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdminRepo extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(String email); // fetch by email only
}
