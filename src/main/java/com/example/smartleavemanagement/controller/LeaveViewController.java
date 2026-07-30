package com.example.smartleavemanagement.controller;

import com.example.smartleavemanagement.service.LeaveService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class LeaveViewController {

    @Autowired
    private LeaveService leaveService;

    @GetMapping("/leave-list")
    public String leaveList(Model model, HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        model.addAttribute("leaves", leaveService.getAllLeaves());

        return "leaves";
    }

    @GetMapping("/approve-leave/{id}")
    public String approveLeave(@PathVariable int id,
                               HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        leaveService.approveLeave(id);

        return "redirect:/leave-list";
    }

    @GetMapping("/reject-leave/{id}")
    public String rejectLeave(@PathVariable int id,
                              HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        leaveService.rejectLeave(id);

        return "redirect:/leave-list";
    }
}