package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidPlanDurationException;

public class NutritionPlan extends Plan {
    private int dailyCalories;
    private int mealsPerDay;
    private String planType;

    public NutritionPlan(int dailyCalories, int mealsPerDay,
                         String planType, double monthlyCost) {
        super(monthlyCost);
        this.dailyCalories = dailyCalories;
        this.mealsPerDay = mealsPerDay;
        this.planType = planType;
    }

    // Getters
    public int getDailyCalories() {
        return dailyCalories;
    }

    public int getMealsPerDay() {
        return mealsPerDay;
    }

    public String getPlanType() {
        return planType;
    }

    // Setters
    public void setDailyCalories(int dailyCalories) {
        this.dailyCalories = dailyCalories;
    }

    public void setMealsPerDay(int mealsPerDay) {
        this.mealsPerDay = mealsPerDay;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }

    @Override
    public double calculateTotalCost(int durationInMonths) throws InvalidPlanDurationException {
        if (durationInMonths <= 0) {
            throw new InvalidPlanDurationException("Nutrition plan duration must be greater than 0.");
        }
        return getMonthlyCost() * durationInMonths;
    }

    public void displayNutritionPlan() {
        System.out.println("Nutrition Plan");
        System.out.println("Daily Calories: " + dailyCalories);
        System.out.println("Meals Per Day: " + mealsPerDay);
        System.out.println("Plan Type: " + planType);
        System.out.println("Monthly Cost: " + getMonthlyCost());
    }

    @Override
    public String toString() {
        return "NutritionPlan{" +
                "dailyCalories=" + dailyCalories +
                ", mealsPerDay=" + mealsPerDay +
                ", planType='" + planType + '\'' +
                ", monthlyCost=" + getMonthlyCost() +
                '}';
    }
}
