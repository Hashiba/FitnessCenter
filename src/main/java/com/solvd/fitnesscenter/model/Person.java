package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.exceptions.InvalidAgeException;

public abstract class Person {
    private String name;
    private int age;
    private String phoneNumber;

    // The whole exercise is more modeled as a 90's gym than a mobile app
    public Person(String name, int age, String phoneNumber) throws InvalidAgeException {
        this.name = name;
        setAge(age);
        this.phoneNumber = phoneNumber;
    }

    public abstract String getRole();

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) throws InvalidAgeException {
        if (age <= 0 || age > 120) {
            throw new InvalidAgeException("Invalid age: " + age + ". Age must be between 1 and 120.");
        }
        this.age = age;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // final method example:
    // subclasses can use it, but they cannot override it
    public final void displayBasicInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone Number: " + phoneNumber);
    }

    public boolean isAdult() {
        return age >= 18;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
