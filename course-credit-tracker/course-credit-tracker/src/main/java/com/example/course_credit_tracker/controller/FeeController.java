package com.example.course_credit_tracker.controller;

import com.example.course_credit_tracker.entity.Fee;
import com.example.course_credit_tracker.service.FeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/fees")
@CrossOrigin(origins = "http://localhost:4200")
public class FeeController {

    @Autowired
    private FeeService feeService;

    // Get fee details by student ID
    @GetMapping("/student/{id}")
    public ResponseEntity<?> getFeeByStudentId(@PathVariable Long id) {
        Optional<Fee> feeOpt = feeService.getFeeDetailsByStudentId(id);
        if (feeOpt.isPresent()) {
            return ResponseEntity.ok(feeOpt.get());
        } else {
            return ResponseEntity.status(404).body("Student not found or no fee details available");
        }
    }
    // Update fee amounts
    @PutMapping("/student/{id}/update-fees")
    public ResponseEntity<?> updateFees(@PathVariable Long id, @RequestBody Map<String, Double> updates) {
        Double paidAmount = updates.get("paidAmount");
        Double totalAmount = updates.get("totalAmount");

        Optional<Fee> updatedFee = feeService.updateFee(id, paidAmount, totalAmount);

        if (updatedFee.isPresent()) {
            return ResponseEntity.ok(updatedFee.get());
        } else {
            return ResponseEntity.status(404).body("Student not found");
        }
    }
}
