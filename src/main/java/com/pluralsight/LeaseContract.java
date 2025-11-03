package com.pluralsight;

import java.time.LocalDate;

public class LeaseContract extends Contract{
    private double expectedEndingValue;
    private double leasingFee;

    public LeaseContract(LocalDate localDate, String customerName, String customerEmail, Vehicle vehicleSold) {
        super(localDate, customerName, customerEmail, vehicleSold);
    }

    public double getExpectedEndingValue() {
        return expectedEndingValue;
    }

    public void setExpectedEndingValue(double expectedEndingValue) {
        this.expectedEndingValue = expectedEndingValue;
    }

    public double getLeasingFee() {
        return leasingFee;
    }

    public void setLeasingFee(double leasingFee) {
        this.leasingFee = leasingFee;
    }

    @Override
    public double getTotalPrice() {
        return 0;
    }

    @Override
    public double getMonthlyPayment() {
        return 0;
    }
}
