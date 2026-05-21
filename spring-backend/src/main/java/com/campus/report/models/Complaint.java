package com.campus.report.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "complaints")
public class Complaint {
    @Id
    private String id;
    
    private String title;
    private String category; // 'Infrastructure', 'Academic', 'Hostel', 'Cafeteria', 'Other'
    private String description;
    
    @Builder.Default
    private String status = "Pending"; // 'Pending', 'In-Progress', 'Resolved'
    
    private String student; // ObjectId string referencing User
    private String studentName;
    private String studentEmail;
    
    @CreatedDate
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
