package com.solvd.fitnesscenter.interfaces;

import com.solvd.fitnesscenter.model.Plan;

@FunctionalInterface
public interface PlanFormatter {
    String format(Plan plan);
}
