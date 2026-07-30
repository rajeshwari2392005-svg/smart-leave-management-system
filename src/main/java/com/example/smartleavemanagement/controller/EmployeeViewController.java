package com.example.smartleavemanagement.controller;

import com.example.smartleavemanagement.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeViewController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employee-list")
    public String employeeList(
            @RequestParam(required = false) String keyword,
            Model model,
            HttpSession session) {

        // Login check
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("employees",
                    employeeService.searchEmployees(keyword));
        } else {
            model.addAttribute("employees",
                    employeeService.getAllEmployees());
        }

        model.addAttribute("keyword", keyword);

        return "employees";
    }
}