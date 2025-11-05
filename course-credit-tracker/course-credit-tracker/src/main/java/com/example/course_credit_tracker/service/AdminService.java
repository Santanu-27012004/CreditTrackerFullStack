package com.example.course_credit_tracker.service;

import com.example.course_credit_tracker.entity.Admin;
import com.example.course_credit_tracker.repository.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepository;

    // Register admin
    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    // Admin login
    public Optional<Admin> login(String email, String password) {
        Optional<Admin> adminOpt = adminRepository.findByEmail(email.trim());
        if (adminOpt.isPresent()) {
            Admin admin = adminOpt.get();
            // Compare password after trimming
            if (admin.getPassword().trim().equals(password.trim())) {
                return Optional.of(admin);
            }
        }
        return Optional.empty();
    }

    // Get all admins
    public Iterable<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
}
