package com.erp.microfinance.service;

import com.erp.microfinance.dto.AnalyticsMetrics;
import com.erp.microfinance.model.Gender;
import com.erp.microfinance.model.LoanApplication;
import com.erp.microfinance.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class AnalyticsService {

    private final LoanApplicationRepository repository;

    public AnalyticsService(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public AnalyticsMetrics getMetrics() {
        List<LoanApplication> applications = repository.findAll();
        if (applications.isEmpty()) {
            return new AnalyticsMetrics(BigDecimal.ZERO, 0, "Нет данных", 0, 0, 0);
        }

        BigDecimal totalAmount = applications.stream()
                .map(LoanApplication::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal averageAmount = totalAmount.divide(
                BigDecimal.valueOf(applications.size()),
                2,
                RoundingMode.HALF_UP
        );

        double averageAge = applications.stream()
                .mapToInt(LoanApplication::getAge)
                .average()
                .orElse(0);

        long maleCount = applications.stream()
                .filter(application -> application.getGender() == Gender.MALE)
                .count();
        long femaleCount = applications.size() - maleCount;
        String leadingGender = resolveLeadingGender(maleCount, femaleCount);

        return new AnalyticsMetrics(
                averageAmount,
                Math.round(averageAge * 10.0) / 10.0,
                leadingGender,
                maleCount,
                femaleCount,
                applications.size()
        );
    }

    private String resolveLeadingGender(long maleCount, long femaleCount) {
        if (maleCount == femaleCount) {
            return "Поровну";
        }
        return maleCount > femaleCount ? Gender.MALE.getDisplayName() : Gender.FEMALE.getDisplayName();
    }
}
