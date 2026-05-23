package com.erp.microfinance.repository;

import com.erp.microfinance.model.ApplicationStatus;
import com.erp.microfinance.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    long countByStatus(ApplicationStatus status);

    long countByCreatedAtGreaterThanEqual(LocalDateTime createdAt);

    List<LoanApplication> findAllByOrderByCreatedAtDesc();

    List<LoanApplication> findTop6ByOrderByCreatedAtDesc();
}
