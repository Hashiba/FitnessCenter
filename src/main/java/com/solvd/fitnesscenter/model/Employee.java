package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAgeException;

public abstract class Employee extends Person {
    private String employeeId;
    private double salary;
    private String department;

    public Employee(String name, int age, String phoneNumber,
                    String employeeId, double salary, String department) throws InvalidAgeException {
        super(name, age, phoneNumber);
        this.employeeId = employeeId;
        this.salary = salary;
        this.department = department;
    }

    public abstract void performDuties();

    // Getters
    public String getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    // Setters
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}
