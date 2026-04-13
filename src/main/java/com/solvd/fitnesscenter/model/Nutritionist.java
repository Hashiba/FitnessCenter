package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAgeException;
import com.solvd.fitnesscenter.interfaces.DietManageable;

public class Nutritionist extends Specialist implements DietManageable {
    private String licenseNumber;
    private double consultationFee;

    public Nutritionist(String name, int age, String phoneNumber,
                        String employeeId, double salary, String department,
                        String licenseNumber, double consultationFee) throws InvalidAgeException {
        super(name, age, phoneNumber, employeeId, salary, department);
        this.licenseNumber = licenseNumber;
        this.consultationFee = consultationFee;
    }

    @Override
    public String getRole() {
        return "Nutritionist";
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " is preparing nutrition recommendations for clients.");
    }

    @Override
    public String makeRecommendation(Client client) {
        return "Recommended daily calories: " + recommendDailyCalories(client);
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public int recommendDailyCalories(Client client) {
        return switch (client.getFitnessGoal()) {
            case LOSE_WEIGHT -> 1800;
            case GAIN_MUSCLE -> 2800;
            case IMPROVE_ENDURANCE -> 2400;
            case GENERAL_FITNESS -> 2200;
        };
    }

    public void displayNutritionistProfile() {
        System.out.println("Nutritionist Name: " + getName());
        System.out.println("License Number: " + licenseNumber);
        System.out.println("Consultation Fee: $" + consultationFee);
    }

    @Override
    public String toString() {
        return "Nutritionist{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", employeeId='" + getEmployeeId() + '\'' +
                ", salary=" + getSalary() +
                ", department='" + getDepartment() + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", consultationFee=" + consultationFee +
                '}';
    }
}
