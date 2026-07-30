package com.example.smartleavemanagement.service;

import com.example.smartleavemanagement.entity.LeaveRequest;
import org.springframework.stereotype.Service;

import com.example.smartleavemanagement.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    // Apply Leave
    public LeaveRequest applyLeave(LeaveRequest leaveRequest) {

        leaveRequest.setStatus("Pending");
        return leaveRepository.save(leaveRequest);
    }

    // Get All Leave Requests
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepository.findAll();
    }

    // Approve Leave
    public String approveLeave(int id) {

        LeaveRequest leave = leaveRepository.findById(id).orElse(null);

        if (leave != null) {
            leave.setStatus("Approved");
            leaveRepository.save(leave);
            return "Leave Approved Successfully";
        }

        return "Leave Request Not Found";
    }

    // Reject Leave
    public String rejectLeave(int id) {

        LeaveRequest leave = leaveRepository.findById(id).orElse(null);

        if (leave != null) {
            leave.setStatus("Rejected");
            leaveRepository.save(leave);
            return "Leave Rejected Successfully";
        }

        return "Leave Request Not Found";
    }



    public long getPendingCount() {
        return leaveRepository.findAll()
                .stream()
                .filter(l -> l.getStatus().equalsIgnoreCase("Pending"))
                .count();
    }

    public long getApprovedCount() {
        return leaveRepository.findAll()
                .stream()
                .filter(l -> l.getStatus().equalsIgnoreCase("Approved"))
                .count();
    }

    public long getRejectedCount() {
        return leaveRepository.findAll()
                .stream()
                .filter(l -> l.getStatus().equalsIgnoreCase("Rejected"))
                .count();
    }
}