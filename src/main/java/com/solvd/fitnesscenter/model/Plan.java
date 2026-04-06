package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidPlanDurationException;
import com.solvd.fitnesscenter.interfaces.Payable;

public abstract class Plan implements Payable {
    private double monthlyCost;

    public Plan(double monthlyCost) {
        this.monthlyCost = monthlyCost;
    }

    public double getMonthlyCost() {
        return monthlyCost;
    }

    public void setMonthlyCost(double monthlyCost) {
        this.monthlyCost = monthlyCost;
    }

    @Override
    public abstract double calculateTotalCost(int durationInMonths) throws InvalidPlanDurationException;

    @Override
    public String toString() {
        return "Plan{" +
                "monthlyCost=" + monthlyCost +
                '}';
    }
}
