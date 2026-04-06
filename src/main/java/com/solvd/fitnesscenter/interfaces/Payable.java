package com.solvd.fitnesscenter.interfaces;

import com.solvd.fitnesscenter.exceptions.InvalidPlanDurationException;

public interface Payable {
    double calculateTotalCost(int durationInMonths) throws InvalidPlanDurationException;
}
