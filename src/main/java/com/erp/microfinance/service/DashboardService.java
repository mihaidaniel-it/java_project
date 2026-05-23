package com.erp.microfinance.service;

import com.erp.microfinance.dto.DashboardMetrics;
import com.erp.microfinance.model.ApplicationStatus;
import com.erp.microfinance.model.LoanApplication;
import com.erp.microfinance.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DashboardService {

    private final LoanApplicationRepository repository;

    public DashboardService(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public DashboardMetrics getMetrics() {
        long approved = repository.countByStatus(ApplicationStatus.APPROVED);
        long rejected = repository.countByStatus(ApplicationStatus.REJECTED);
        long total = approved + rejected;
        long weekly = repository.countByCreatedAtGreaterThanEqual(LocalDateTime.now().minusDays(7));

        return new DashboardMetrics(
                approved,
                weekly,
                total,
                approved,
                rejected,
                percent(approved, total),
                percent(rejected, total)
        );
    }

    @Transactional(readOnly = true)
    public List<LoanApplication> getRecentApplications() {
        return repository.findTop6ByOrderByCreatedAtDesc();
    }

    private double percent(long part, long total) {
        if (total == 0) {
            return 0;
        }
        return Math.round((part * 1000.0) / total) / 10.0;
    }
}
