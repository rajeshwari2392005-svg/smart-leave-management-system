package com.example.smartleavemanagement.controller;

import com.example.smartleavemanagement.service.EmployeeService;
import com.example.smartleavemanagement.service.LeaveService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private LeaveService leaveService;

    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        // Login check
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        model.addAttribute("username", session.getAttribute("user"));

        model.addAttribute("employeeCount", employeeService.getAllEmployees().size());
        model.addAttribute("leaveCount", leaveService.getAllLeaves().size());
        model.addAttribute("pendingCount", leaveService.getPendingCount());
        model.addAttribute("approvedCount", leaveService.getApprovedCount());
        model.addAttribute("rejectedCount", leaveService.getRejectedCount());

        return "dashboard";
    }
}