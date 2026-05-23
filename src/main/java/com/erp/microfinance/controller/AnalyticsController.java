package com.erp.microfinance.controller;

import com.erp.microfinance.service.AnalyticsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/analytics")
    public String analytics(Model model) {
        model.addAttribute("metrics", analyticsService.getMetrics());
        model.addAttribute("activePage", "analytics");
        model.addAttribute("pageTitle", "Аналитика кредитования");
        return "analytics";
    }
}
