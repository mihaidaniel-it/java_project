package com.erp.microfinance.service;

import com.erp.microfinance.model.Client;
import com.erp.microfinance.model.Loan;
import com.erp.microfinance.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan createLoan(Client client, Double amount, Integer termMonths) {

        Loan loan = new Loan();
        loan.setClient(client);
        loan.setAmount(amount);
        loan.setTermMonths(termMonths);
        loan.setInterestRate(10.0); // фикс для MVP
        loan.setStatus("ACTIVE");

        return loanRepository.save(loan);
    }

    public List<Loan> getAll() {
        return loanRepository.findAll();
    }
}