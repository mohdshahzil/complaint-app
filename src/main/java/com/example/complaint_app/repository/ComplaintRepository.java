package com.example.complaint_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.complaint_app.model.Complaint;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
}
