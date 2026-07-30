package com.example.smartleavemanagement.controller;

import com.example.smartleavemanagement.entity.LeaveRequest;
import com.example.smartleavemanagement.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @PostMapping("/apply")
    public LeaveRequest applyLeave(@RequestBody LeaveRequest leaveRequest) {
        return leaveService.applyLeave(leaveRequest);
    }

    @GetMapping
    public List<LeaveRequest> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    @PutMapping("/{id}/approve")
    public String approveLeave(@PathVariable int id) {
        return leaveService.approveLeave(id);
    }

    @PutMapping("/{id}/reject")
    public String rejectLeave(@PathVariable int id) {
        return leaveService.rejectLeave(id);
    }
}