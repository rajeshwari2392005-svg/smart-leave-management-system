package com.example.smartleavemanagement.controller;

import com.example.smartleavemanagement.entity.LeaveRequest;
import com.example.smartleavemanagement.service.LeaveService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LeaveFormController {

    @Autowired
    private LeaveService leaveService;

    @GetMapping("/apply-leave")
    public String applyLeave(HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        return "apply-leave";
    }

    @PostMapping("/saveLeave")
    public String saveLeave(@ModelAttribute LeaveRequest leaveRequest,
                            HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        leaveService.applyLeave(leaveRequest);

        return "redirect:/leave-list";
    }
}