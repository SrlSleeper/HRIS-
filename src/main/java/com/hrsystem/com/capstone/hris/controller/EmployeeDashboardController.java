package com.hrsystem.com.capstone.hris.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeeDashboardController {

    @GetMapping("/employee/dashboard")
    public String dashboard() {
        return "employee/dashboard";
    }
}
