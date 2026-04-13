package com.solvd.fitnesscenter.model;

import com.solvd.fitnesscenter.enums.MembershipType;
import com.solvd.fitnesscenter.exceptions.InvalidPlanDurationException;
import com.solvd.fitnesscenter.interfaces.Payable;

public class Membership implements Payable {
    private MembershipType membershipType;
    private int durationInMonths;
    private double monthlyFee;
    private boolean active;

    public static final double REGISTRATION_FEE = 25.0;

    public Membership(MembershipType membershipType, int durationInMonths,
                      double monthlyFee, boolean active) {
        this.membershipType = membershipType;
        this.durationInMonths = durationInMonths;
        this.monthlyFee = monthlyFee;
        this.active = active;
    }

    public Membership(String membershipType, int durationInMonths,
                      double monthlyFee, boolean active) {
        this(MembershipType.fromString(membershipType), durationInMonths, monthlyFee, active);
    }

    // Getters
    public MembershipType getMembershipType() {
        return membershipType;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public boolean isActive() {
        return active;
    }

    // Setters
    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public void setDurationInMonths(int durationInMonths) {
        this.durationInMonths = durationInMonths;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // old method kept because your Main already uses it
    public double calculateTotalMembershipCost() throws InvalidPlanDurationException {
        if (durationInMonths <= 0) {
            throw new InvalidPlanDurationException("Membership duration must be greater than 0.");
        }
        return durationInMonths * monthlyFee;
    }

    // interface method
    @Override
    public double calculateTotalCost(int durationInMonths) throws InvalidPlanDurationException {
        if (durationInMonths <= 0) {
            throw new InvalidPlanDurationException("Membership duration must be greater than 0.");
        }
        return (durationInMonths * monthlyFee) + REGISTRATION_FEE;
    }

    public void cancelMembership() {
        active = false;
    }

    public void displayMembershipInfo() {
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration In Months: " + durationInMonths);
        System.out.println("Monthly Fee: $" + monthlyFee);
        System.out.println("Active: " + active);
    }

    @Override
    public String toString() {
        return "Membership{" +
                "membershipType='" + membershipType + '\'' +
                ", durationInMonths=" + durationInMonths +
                ", monthlyFee=" + monthlyFee +
                ", active=" + active +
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

        Membership other = (Membership) obj;

        return durationInMonths == other.durationInMonths
                && Double.compare(monthlyFee, other.monthlyFee) == 0
                && active == other.active
                && membershipType.equals(other.membershipType);
    }

    @Override
    public int hashCode() {
        int result = membershipType.hashCode();
        result = 31 * result + durationInMonths;

        long temp = Double.doubleToLongBits(monthlyFee);
        result = 31 * result + (int) (temp ^ (temp >>> 32));

        result = 31 * result + (active ? 1 : 0);

        return result;
    }
}
