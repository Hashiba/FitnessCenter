package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAssessmentDataException;
import com.solvd.fitnesscenter.interfaces.Assessable;

public class FitnessAssessment implements Assessable {
    private String clientName;
    private double bodyMassIndex;
    private int recommendedMonths;
    private String healthNotes;

    public FitnessAssessment(String clientName, double bodyMassIndex,
                             int recommendedMonths, String healthNotes) throws InvalidAssessmentDataException {
        this.clientName = clientName;

        if (bodyMassIndex <= 0) {
            throw new InvalidAssessmentDataException("BMI must be greater than 0.");
        }

        if (recommendedMonths <= 0) {
            throw new InvalidAssessmentDataException("Recommended months must be greater than 0.");
        }

        this.bodyMassIndex = bodyMassIndex;
        this.recommendedMonths = recommendedMonths;
        this.healthNotes = healthNotes;
    }

    // Getters
    public String getClientName() {
        return clientName;
    }

    public double getBodyMassIndex() {
        return bodyMassIndex;
    }

    public int getRecommendedMonths() {
        return recommendedMonths;
    }

    public String getHealthNotes() {
        return healthNotes;
    }

    // Setters
    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setBodyMassIndex(double bodyMassIndex) throws InvalidAssessmentDataException {
        if (bodyMassIndex <= 0) {
            throw new InvalidAssessmentDataException("BMI must be greater than 0.");
        }
        this.bodyMassIndex = bodyMassIndex;
    }

    public void setRecommendedMonths(int recommendedMonths) throws InvalidAssessmentDataException {
        if (recommendedMonths <= 0) {
            throw new InvalidAssessmentDataException("Recommended months must be greater than 0.");
        }
        this.recommendedMonths = recommendedMonths;
    }

    public void setHealthNotes(String healthNotes) {
        this.healthNotes = healthNotes;
    }

    // static method example
    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25.0) {
            return "Normal weight";
        } else if (bmi < 30.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    // non-static version that uses the static method
    public String getBMICategory() {
        return getBMICategory(bodyMassIndex);
    }

    @Override
    public void performAssessment() {
        System.out.println("Performing fitness assessment for " + clientName + "...");
        displayAssessmentSummary();
    }

    public void displayAssessmentSummary() {
        System.out.println("Client Name: " + clientName);
        System.out.println("BMI: " + bodyMassIndex);
        System.out.println("BMI Category: " + getBMICategory());
        System.out.println("Recommended Program Duration: " + recommendedMonths + " months");
        System.out.println("Health Notes: " + healthNotes);
    }

    @Override
    public String toString() {
        return "FitnessAssessment{" +
                "clientName='" + clientName + '\'' +
                ", bodyMassIndex=" + bodyMassIndex +
                ", recommendedMonths=" + recommendedMonths +
                ", healthNotes='" + healthNotes + '\'' +
                '}';
    }
}
