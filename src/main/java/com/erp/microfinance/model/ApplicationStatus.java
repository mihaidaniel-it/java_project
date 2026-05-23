package com.erp.microfinance.model;

public enum ApplicationStatus {
    APPROVED("Одобрено"),
    REJECTED("Не одобрено");

    private final String displayName;

    ApplicationStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
