package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAgeException;

public abstract class Specialist extends Employee {

    public Specialist(String name, int age, String phoneNumber,
                      String employeeId, double salary, String department) throws InvalidAgeException {
        super(name, age, phoneNumber, employeeId, salary, department);
    }

    public abstract String makeRecommendation(Client client);

    @Override
    public String toString() {
        return "Specialist{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", employeeId='" + getEmployeeId() + '\'' +
                ", salary=" + getSalary() +
                ", department='" + getDepartment() + '\'' +
                '}';
    }
}
