package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.enums.ActivityLevel;
import com.solvd.fitnesscenter.enums.FitnessGoal;
import com.solvd.fitnesscenter.exceptions.InvalidAgeException;
import com.solvd.fitnesscenter.interfaces.Registrable;

public class Client extends Person implements Registrable {
    private double currentWeight;
    private double height;
    private ActivityLevel activityLevel;
    private FitnessGoal fitnessGoal;

    private static int totalClients = 0;
    public static final String FITNESS_CENTER_NAME = "Gold's Gym VENICE Fitness Center";

    static {
        System.out.println("Client class loaded. Fitness Center system is ready.");
    }

    public Client(String name, int age, String phoneNumber,
                  double currentWeight, double height,
                  ActivityLevel activityLevel, FitnessGoal fitnessGoal) throws InvalidAgeException {
        super(name, age, phoneNumber);
        this.currentWeight = currentWeight;
        this.height = height;
        this.activityLevel = activityLevel;
        this.fitnessGoal = fitnessGoal;
        totalClients++;
    }

    public Client(String name, int age, String phoneNumber,
                  double currentWeight, double height,
                  String activityLevel, String fitnessGoal) throws InvalidAgeException {
        this(name, age, phoneNumber, currentWeight, height,
                ActivityLevel.fromString(activityLevel),
                FitnessGoal.fromString(fitnessGoal));
    }

    @Override
    public String getRole() {
        return "Client";
    }

    @Override
    public void register() {
        System.out.println(getName() + " has been registered in " + FITNESS_CENTER_NAME + ".");
    }

    public static int getTotalClients() {
        return totalClients;
    }

    // Getters
    public double getCurrentWeight() {
        return currentWeight;
    }

    public double getHeight() {
        return height;
    }

    public ActivityLevel getActivityLevel() {
        return activityLevel;
    }

    public FitnessGoal getFitnessGoal() {
        return fitnessGoal;
    }

    // Setters
    public void setCurrentWeight(double currentWeight) {
        this.currentWeight = currentWeight;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setActivityLevel(ActivityLevel activityLevel) {
        this.activityLevel = activityLevel;
    }

    public void setFitnessGoal(FitnessGoal fitnessGoal) {
        this.fitnessGoal = fitnessGoal;
    }

    // Calculate BMI = weight / (height * height)
    public double calculateBMI() {
        return currentWeight / (height * height);
    }

    public void updateWeight(double newWeight) {
        this.currentWeight = newWeight;
    }

    public void displayClientGoal() {
        System.out.println(getName() + "'s fitness goal is: " + fitnessGoal);
    }

    @Override
    public String toString() {
        return "Client{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", currentWeight=" + currentWeight +
                ", height=" + height +
                ", activityLevel='" + activityLevel + '\'' +
                ", fitnessGoal='" + fitnessGoal + '\'' +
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

        Client other = (Client) obj;

        return getAge() == other.getAge()
                && getName().equals(other.getName())
                && getPhoneNumber().equals(other.getPhoneNumber());
    }

    @Override
    public int hashCode() {
        int result = getName().hashCode();
        result = 31 * result + getAge();
        result = 31 * result + getPhoneNumber().hashCode();
        return result;
    }
}
