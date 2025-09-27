package com.example.complaint_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.complaint_app.model.Complaint;
import com.example.complaint_app.repository.ComplaintRepository;

@Service
public class ComplaintService {

    private final ComplaintRepository repo;

    public ComplaintService(ComplaintRepository repo) {
        this.repo = repo;
    }

    public void submit(Complaint c) {
        repo.save(c);
    }

    public List<Complaint> list() {
        return repo.findAll();
    }
}


