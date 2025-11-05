package com.example.course_credit_tracker.controller;

import com.example.course_credit_tracker.entity.Admin;
import com.example.course_credit_tracker.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admins")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Admin admin) {
        Optional<Admin> loggedIn = adminService.login(admin.getEmail(), admin.getPassword());

        if (loggedIn.isPresent()) {
            // Return JSON message for frontend
            return ResponseEntity.ok(Map.of("message", "Login successful"));
        } else {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
        }
    }
}
