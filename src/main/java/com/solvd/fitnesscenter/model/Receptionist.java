package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAgeException;

public class Receptionist extends SupportStaff {
    private String shift;
    private int deskNumber;

    public Receptionist(String name, int age, String phoneNumber,
                        String employeeId, double salary, String department,
                        String shift, int deskNumber) throws InvalidAgeException {
        super(name, age, phoneNumber, employeeId, salary, department);
        this.shift = shift;
        this.deskNumber = deskNumber;
    }

    @Override
    public String getRole() {
        return "Receptionist";
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " is working at the front desk and registering clients.");
    }

    public String getShift() {
        return shift;
    }

    public int getDeskNumber() {
        return deskNumber;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    public void setDeskNumber(int deskNumber) {
        this.deskNumber = deskNumber;
    }

    public void registerClient(Client client) {
        System.out.println("Receptionist " + getName() + " is registering client " + client.getName() + ".");
        client.register();
    }

    public void displayReceptionistInfo() {
        System.out.println("Receptionist Name: " + getName());
        System.out.println("Shift: " + shift);
        System.out.println("Desk Number: " + deskNumber);
    }

    @Override
    public String toString() {
        return "Receptionist{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", employeeId='" + getEmployeeId() + '\'' +
                ", salary=" + getSalary() +
                ", department='" + getDepartment() + '\'' +
                ", shift='" + shift + '\'' +
                ", deskNumber=" + deskNumber +
                '}';
    }
}
