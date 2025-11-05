package com.example.course_credit_tracker.controller;

import com.example.course_credit_tracker.entity.Student;
import com.example.course_credit_tracker.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:4200") // Allow Angular frontend
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Signup
    @PostMapping("/auth/signup")
    public Student signup(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // Login
    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Student student) {
        Optional<Student> existingStudent = studentService.login(student.getEmail(), student.getPassword());

        if (existingStudent.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Login successful!");
            response.put("student", existingStudent.get());
            return ResponseEntity.ok(response); // 200 OK
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Invalid email or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }



    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Update student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
    

}
