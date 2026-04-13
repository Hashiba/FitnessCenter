package com.solvd.fitnesscenter.enums;

public enum ActivityLevel {
    LOW,
    MODERATE,
    HIGH;

    public static ActivityLevel fromString(String value) {
        return ActivityLevel.valueOf(value.trim().toUpperCase());
    }
}
