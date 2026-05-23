package com.erp.microfinance.controller;

import com.erp.microfinance.service.LoanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping("/loans")
    public String loansPage(Model model) {
        model.addAttribute("loans", loanService.getAll());
        return "loans";
    }
}