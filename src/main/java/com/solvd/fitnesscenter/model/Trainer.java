package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAgeException;
import com.solvd.fitnesscenter.interfaces.Trainable;

public class Trainer extends Specialist implements Trainable {
    private String specialization;
    private int yearsOfExperience;

    public Trainer(String name, int age, String phoneNumber,
                   String employeeId, double salary, String department,
                   String specialization, int yearsOfExperience) throws InvalidAgeException {
        super(name, age, phoneNumber, employeeId, salary, department);
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public String getRole() {
        return "Trainer";
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " is guiding clients through workout routines.");
    }

    @Override
    public String makeRecommendation(Client client) {
        return recommendTrainingLevel(client);
    }

    // Getters
    public String getSpecialization() {
        return specialization;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    // Setters
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public String recommendTrainingLevel(Client client) {
        if (client.getActivityLevel().equalsIgnoreCase("low")) {
            return "Beginner";
        } else if (client.getActivityLevel().equalsIgnoreCase("moderate")) {
            return "Intermediate";
        } else {
            return "Advanced";
        }
    }

    public void displayTrainerProfile() {
        System.out.println("Trainer Name: " + getName());
        System.out.println("Specialization: " + specialization);
        System.out.println("Years of Experience: " + yearsOfExperience);
    }

    @Override
    public String toString() {
        return "Trainer{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", employeeId='" + getEmployeeId() + '\'' +
                ", salary=" + getSalary() +
                ", department='" + getDepartment() + '\'' +
                ", specialization='" + specialization + '\'' +
                ", yearsOfExperience=" + yearsOfExperience +
                '}';
    }
}
