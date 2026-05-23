package com.erp.microfinance.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "loans")
@Data
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private Double interestRate;
    private Integer termMonths;
    private String status; // ACTIVE / CLOSED

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}
