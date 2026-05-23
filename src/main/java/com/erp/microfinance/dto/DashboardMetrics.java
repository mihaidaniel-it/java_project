package com.erp.microfinance.dto;

public record DashboardMetrics(
        long activeLoans,
        long weeklyApplications,
        long totalApplications,
        long approvedApplications,
        long rejectedApplications,
        double approvedPercent,
        double rejectedPercent
) {
}
