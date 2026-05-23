package com.erp.microfinance.dto;

import java.math.BigDecimal;

public record AnalyticsMetrics(
        BigDecimal averageLoanAmount,
        double averageClientAge,
        String leadingGender,
        long maleApplications,
        long femaleApplications,
        long totalApplications
) {
}
