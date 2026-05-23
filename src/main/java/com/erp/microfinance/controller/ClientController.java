package com.erp.microfinance.controller;

import com.erp.microfinance.model.ApplicationStatus;
import com.erp.microfinance.model.Gender;
import com.erp.microfinance.model.LoanApplication;
import com.erp.microfinance.service.LoanApplicationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final LoanApplicationService applicationService;

    public ClientController(LoanApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    public String clients(Model model) {
        prepareClientsPage(model, new LoanApplication());
        return "clients";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("loanApplication") LoanApplication loanApplication,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            prepareClientsPage(model, loanApplication);
            return "clients";
        }
        applicationService.create(loanApplication);
        return "redirect:/clients";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute LoanApplication loanApplication,
                         BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) {
            applicationService.update(id, loanApplication);
        }
        return "redirect:/clients";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        applicationService.delete(id);
        return "redirect:/clients";
    }

    private void prepareClientsPage(Model model, LoanApplication loanApplication) {
        model.addAttribute("loanApplication", loanApplication);
        model.addAttribute("applications", applicationService.getAll());
        model.addAttribute("statuses", ApplicationStatus.values());
        model.addAttribute("genders", Gender.values());
        model.addAttribute("activePage", "clients");
        model.addAttribute("pageTitle", "Клиенты и заявки");
    }
}
