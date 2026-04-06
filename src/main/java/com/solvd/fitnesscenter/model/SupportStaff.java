package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAgeException;

public abstract class SupportStaff extends Employee {

    public SupportStaff(String name, int age, String phoneNumber,
                        String employeeId, double salary, String department) throws InvalidAgeException {
        super(name, age, phoneNumber, employeeId, salary, department);
    }

    @Override
    public String toString() {
        return "SupportStaff{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", employeeId='" + getEmployeeId() + '\'' +
                ", salary=" + getSalary() +
                ", department='" + getDepartment() + '\'' +
                '}';
    }
}
