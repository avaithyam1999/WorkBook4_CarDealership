package com.pluralsight;

import java.time.LocalDate;

public class SalesContract extends Contract {
    private double salesTaxAmount;
    private double recordingFee;
    private double processingFee;;
    private boolean isFinanced;

    public SalesContract(LocalDate localDate, String customerName, String customerEmail, Vehicle vehicleSold, boolean isFinanced) {
        super(localDate, customerName, customerEmail, vehicleSold);
        this.isFinanced = isFinanced;
    }

    public double getSalesTaxAmount() {
        return getVehicleSold().getPrice() * .05;
    }

    public void setSalesTaxAmount(double salesTaxAmount) {
        this.salesTaxAmount = salesTaxAmount;
    }

    public double getRecordingFee() {
        return 100.00;
    }

    public void setRecordingFee(double recordingFee) {
        this.recordingFee = recordingFee;
    }

    public boolean isFinanced() {
        return isFinanced;
    }

    public void setFinanced(boolean financed) {
        isFinanced = financed;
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
