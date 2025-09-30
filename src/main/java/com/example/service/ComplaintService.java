package com.example.complaintmanagement.service;

import com.example.complaintmanagement.entity.Complaint;
import com.example.complaintmanagement.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    public Complaint createComplaint(Complaint complaint) {
        return complaintRepository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> getComplaintById(Long id) {
        return complaintRepository.findById(id);
    }

    public Complaint updateComplaint(Long id, Complaint updatedComplaint) {
        return complaintRepository.findById(id)
                .map(complaint -> {
                    complaint.setPassengerName(updatedComplaint.getPassengerName());
                    complaint.setFlightNumber(updatedComplaint.getFlightNumber());
                    complaint.setDescription(updatedComplaint.getDescription());
                    complaint.setStatus(updatedComplaint.getStatus());
                    return complaintRepository.save(complaint);
                })
                .orElseThrow(() -> new RuntimeException("Complaint not found with id " + id));
    }

    public void deleteComplaint(Long id) {
        complaintRepository.deleteById(id);
    }
}