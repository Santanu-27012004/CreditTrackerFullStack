package com.example.course_credit_tracker.repository;

import com.example.course_credit_tracker.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<Course, Long> {
    Course findByName(String name);

}
