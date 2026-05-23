package com.erp.microfinance.controller;

import com.erp.microfinance.model.LoanApplication;
import com.erp.microfinance.service.LoanApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class LoanApplicationRestController {

    private final LoanApplicationService service;

    public LoanApplicationRestController(LoanApplicationService service) {
        this.service = service;
    }

    // GET all applications
    @GetMapping
    public ResponseEntity<List<LoanApplication>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // TEMP (для браузера) — создание через GET
    @GetMapping("/test-create")
    public ResponseEntity<LoanApplication> testCreate(
            @RequestParam Long clientId,
            @RequestParam Double amount,
            @RequestParam Integer termMonths) {

        return ResponseEntity
                .status(201)
                .body(service.create(clientId, amount, termMonths));
    }

    // нормальный CREATE (для Postman)
    @PostMapping
    public ResponseEntity<LoanApplication> create(
            @RequestParam Long clientId,
            @RequestParam Double amount,
            @RequestParam Integer termMonths) {

        return ResponseEntity
                .status(201)
                .body(service.create(clientId, amount, termMonths));
    }

    // PROCESS (анализ заявки)
    @PostMapping("/{id}/process")
    public ResponseEntity<LoanApplication> process(@PathVariable Long id) {
        return ResponseEntity.ok(service.process(id));
    }
}