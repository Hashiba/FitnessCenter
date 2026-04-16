package com.solvd.fitnesscenter.enums;

public enum MembershipType {
    BASIC,
    STANDARD,
    PREMIUM;

    public static MembershipType fromString(String value) {
        return MembershipType.valueOf(value.trim().toUpperCase());
    }
}
