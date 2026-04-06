package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidPlanDurationException;

public class WorkoutPlan extends Plan {
    private String goalType;
    private int sessionsPerWeek;
    private int durationInWeeks;

    public WorkoutPlan(String goalType, int sessionsPerWeek,
                       int durationInWeeks, double monthlyCost) {
        super(monthlyCost);
        this.goalType = goalType;
        this.sessionsPerWeek = sessionsPerWeek;
        this.durationInWeeks = durationInWeeks;
    }

    // Getters
    public String getGoalType() {
        return goalType;
    }

    public int getSessionsPerWeek() {
        return sessionsPerWeek;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    // Setters
    public void setGoalType(String goalType) {
        this.goalType = goalType;
    }

    public void setSessionsPerWeek(int sessionsPerWeek) {
        this.sessionsPerWeek = sessionsPerWeek;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public int calculateTotalSessions() {
        return sessionsPerWeek * durationInWeeks;
    }

    @Override
    public double calculateTotalCost(int durationInMonths) throws InvalidPlanDurationException {
        if (durationInMonths <= 0) {
            throw new InvalidPlanDurationException("Workout plan duration must be greater than 0.");
        }
        return getMonthlyCost() * durationInMonths;
    }

    public void displayWorkoutPlan() {
        System.out.println("Workout Plan");
        System.out.println("Goal Type: " + goalType);
        System.out.println("Sessions Per Week: " + sessionsPerWeek);
        System.out.println("Duration In Weeks: " + durationInWeeks);
        System.out.println("Monthly Cost: " + getMonthlyCost());
    }

    @Override
    public String toString() {
        return "WorkoutPlan{" +
                "goalType='" + goalType + '\'' +
                ", sessionsPerWeek=" + sessionsPerWeek +
                ", durationInWeeks=" + durationInWeeks +
                ", monthlyCost=" + getMonthlyCost() +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        WorkoutPlan other = (WorkoutPlan) obj;

        return sessionsPerWeek == other.sessionsPerWeek
                && durationInWeeks == other.durationInWeeks
                && Double.compare(getMonthlyCost(), other.getMonthlyCost()) == 0
                && goalType.equals(other.goalType);
    }

    @Override
    public int hashCode() {
        int result = goalType.hashCode();
        result = 31 * result + sessionsPerWeek;
        result = 31 * result + durationInWeeks;

        long temp = Double.doubleToLongBits(getMonthlyCost());
        result = 31 * result + (int) (temp ^ (temp >>> 32));

        return result;
    }
}
