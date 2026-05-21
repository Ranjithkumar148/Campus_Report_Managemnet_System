package com.campus.report.controllers;

import com.campus.report.dto.ComplaintDto;
import com.campus.report.models.Complaint;
import com.campus.report.repositories.ComplaintRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/admin/complaints")
@RequiredArgsConstructor
public class AdminController {

    private final ComplaintRepository complaintRepository;

    @GetMapping
    public ResponseEntity<?> getAllComplaints() {
        List<Complaint> complaints = complaintRepository.findAllByOrderByCreatedAtDesc();
        return ResponseEntity.ok(complaints);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateComplaintStatus(
            @PathVariable String id,
            @RequestBody ComplaintDto.StatusUpdateRequest request) {

        String status = request.getStatus();
        if (status == null || !Arrays.asList("Pending", "In-Progress", "Resolved").contains(status)) {
            return ResponseEntity.badRequest().body(new AuthController.ErrorMessage("Please provide a valid status"));
        }

        Complaint complaint = complaintRepository.findById(id).orElse(null);
        if (complaint == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new AuthController.ErrorMessage("Complaint not found"));
        }

        complaint.setStatus(status);
        complaintRepository.save(complaint);

        return ResponseEntity.ok(complaint);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComplaint(@PathVariable String id) {
        Complaint complaint = complaintRepository.findById(id).orElse(null);
        if (complaint == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new AuthController.ErrorMessage("Complaint not found"));
        }

        complaintRepository.deleteById(id);
        return ResponseEntity.ok(new AuthController.ErrorMessage("Complaint deleted successfully"));
    }
}
