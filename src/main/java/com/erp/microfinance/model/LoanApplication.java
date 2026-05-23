package com.erp.microfinance.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "loan_applications")
@Data
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private Integer termMonths;

    private String status; // NEW, APPROVED, REJECTED

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}