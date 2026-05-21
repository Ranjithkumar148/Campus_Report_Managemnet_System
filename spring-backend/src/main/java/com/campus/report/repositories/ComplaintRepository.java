package com.campus.report.repositories;

import com.campus.report.models.Complaint;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ComplaintRepository extends MongoRepository<Complaint, String> {
    List<Complaint> findByStudentOrderByCreatedAtDesc(String student);
    List<Complaint> findAllByOrderByCreatedAtDesc();
}
