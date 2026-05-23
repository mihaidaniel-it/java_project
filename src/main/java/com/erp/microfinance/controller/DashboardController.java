package com.erp.microfinance.controller;

import com.erp.microfinance.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("metrics", dashboardService.getMetrics());
        model.addAttribute("recentApplications", dashboardService.getRecentApplications());
        model.addAttribute("activePage", "dashboard");
        model.addAttribute("pageTitle", "Панель решений");
        return "dashboard";
    }
}
