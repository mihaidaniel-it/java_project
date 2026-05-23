package com.erp.microfinance.service;

import com.erp.microfinance.exception.ResourceNotFoundException;
import com.erp.microfinance.model.Client;
import com.erp.microfinance.model.LoanApplication;
import com.erp.microfinance.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository repository;
    private final ClientService clientService;
    private final LoanService loanService;

    public LoanApplicationService(LoanApplicationRepository repository,
                                  ClientService clientService, LoanService loanService) {
        this.repository = repository;
        this.clientService = clientService;
        this.loanService = loanService;
    }

    public List<LoanApplication> getAll() {
        return repository.findAll();
    }

    public LoanApplication getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
    }

    public LoanApplication create(Long clientId, Double amount, Integer termMonths) {

        Client client = clientService.getClientById(clientId);

        LoanApplication app = new LoanApplication();
        app.setClient(client);
        app.setAmount(amount);
        app.setTermMonths(termMonths);
        app.setStatus("NEW");

        return repository.save(app);
    }

    public LoanApplication process(Long id) {

        LoanApplication app = getById(id);

        double income = app.getClient().getIncome();
        double amount = app.getAmount();

        if (income * 10 > amount) {
            app.setStatus("APPROVED");
            loanService.createLoan(
                    app.getClient(),
                    app.getAmount(),
                    app.getTermMonths()
            );

        } else {
            app.setStatus("REJECTED");
        }

        return repository.save(app);
    }
}