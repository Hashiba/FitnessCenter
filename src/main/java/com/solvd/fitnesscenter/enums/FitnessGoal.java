package com.solvd.fitnesscenter.enums;

public enum FitnessGoal {
    LOSE_WEIGHT,
    GAIN_MUSCLE,
    IMPROVE_ENDURANCE,
    GENERAL_FITNESS;

    public static FitnessGoal fromString(String value) {
        String normalizedValue = value.trim().toUpperCase().replace(' ', '_');

        if ("STAY_HEALTHY".equals(normalizedValue)) {
            return GENERAL_FITNESS;
        }

        return FitnessGoal.valueOf(normalizedValue);
    }
}
