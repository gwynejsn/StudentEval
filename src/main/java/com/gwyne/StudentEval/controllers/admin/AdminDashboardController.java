package com.gwyne.StudentEval.controllers.admin;

import com.gwyne.StudentEval.services.admin.AdminDashboardService;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {
    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(AdminDashboardService adminDashboardService) {
        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping("/dashboard")
    public String getDashboard(Model model) {
        model.addAttribute("adminDashboardCounts", adminDashboardService.getCounts());
        return "admin/dashboard";
    }

}
