package com.example.smartleavemanagement.controller;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.smartleavemanagement.entity.Employee;
import com.example.smartleavemanagement.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeFormController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/add-employee")
    public String showEmployeeForm(HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        return "add-employee";
    }

    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute Employee employee,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        employeeService.addEmployee(employee);

        redirectAttributes.addFlashAttribute(
                "success",
                "Employee Added Successfully!"
        );

        return "redirect:/employee-list";
    }

    @GetMapping("/edit-employee/{id}")
    public String editEmployee(@PathVariable int id,
                               Model model,
                               HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        Employee employee = employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);

        return "edit-employee";
    }

    @GetMapping("/delete-employee/{id}")
    public String deleteEmployee(@PathVariable int id,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        employeeService.deleteEmployee(id);

        redirectAttributes.addFlashAttribute(
                "success",
                "Employee Deleted Successfully!"
        );

        return "redirect:/employee-list";
    }

    @PostMapping("/updateEmployee")
    public String updateEmployee(@ModelAttribute Employee employee,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        employeeService.updateEmployee(employee.getId(), employee);

        redirectAttributes.addFlashAttribute(
                "success",
                "Employee Updated Successfully!"
        );

        return "redirect:/employee-list";
    }
}