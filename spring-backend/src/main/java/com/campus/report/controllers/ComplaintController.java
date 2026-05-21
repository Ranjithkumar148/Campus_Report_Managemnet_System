package com.campus.report.controllers;

import com.campus.report.dto.ComplaintDto;
import com.campus.report.models.Complaint;
import com.campus.report.repositories.ComplaintRepository;
import com.campus.report.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@RequiredArgsConstructor
public class ComplaintController {

    private final ComplaintRepository complaintRepository;

    @PostMapping
    public ResponseEntity<?> createComplaint(
            @RequestBody ComplaintDto.CreateRequest request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {

        if (request.getTitle() == null || request.getCategory() == null || request.getDescription() == null) {
            return ResponseEntity.badRequest().body(new AuthController.ErrorMessage("Please provide all fields"));
        }

        Complaint complaint = Complaint.builder()
                .title(request.getTitle())
                .category(request.getCategory())
                .description(request.getDescription())
                .student(userDetails.getId())
                .studentName(userDetails.getName())
                .studentEmail(userDetails.getEmail())
                .build();

        complaintRepository.save(complaint);
        return ResponseEntity.status(HttpStatus.CREATED).body(complaint);
    }

    @GetMapping
    public ResponseEntity<?> getMyComplaints(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        List<Complaint> complaints = complaintRepository.findByStudentOrderByCreatedAtDesc(userDetails.getId());
        return ResponseEntity.ok(complaints);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getComplaint(
            @PathVariable String id,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {

        Complaint complaint = complaintRepository.findById(id).orElse(null);

        if (complaint == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new AuthController.ErrorMessage("Complaint not found"));
        }

        if (!complaint.getStudent().equals(userDetails.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new AuthController.ErrorMessage("Not authorized"));
        }

        return ResponseEntity.ok(complaint);
    }
}
