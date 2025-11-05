package com.example.course_credit_tracker.service;

import com.example.course_credit_tracker.entity.Fee;
import com.example.course_credit_tracker.entity.Student;
import com.example.course_credit_tracker.repository.FeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FeeService {

    @Autowired
    private FeeRepo feeRepo;

    // Get fee details by student ID
    public Optional<Fee> getFeeDetailsByStudentId(Long studentId) {
        Optional<Student> studentOpt = feeRepo.findById(studentId);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            Fee fee = new Fee(
                    student.getId(),
                    student.getName(),
                    student.getCourse(),
                    student.getPaidAmount(),
                    student.getTotalAmount()
            );
            return Optional.of(fee);
        }
        return Optional.empty();
    }

    // ✅ Update fee amounts
    public Optional<Fee> updateFee(Long studentId, Double paidAmount, Double totalAmount) {
        Optional<Student> studentOpt = feeRepo.findById(studentId);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            if (paidAmount != null) student.setPaidAmount(paidAmount);
            if (totalAmount != null) student.setTotalAmount(totalAmount);
            feeRepo.save(student);

            Fee fee = new Fee(
                    student.getId(),
                    student.getName(),
                    student.getCourse(),
                    student.getPaidAmount(),
                    student.getTotalAmount()
            );
            return Optional.of(fee);
        }
        return Optional.empty();
    }
}
