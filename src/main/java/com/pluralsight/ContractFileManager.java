package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractFileManager {
    private static String CONTRACT_FILE_NAME1 = "contracts.csv";

    public void saveContract(Contract contract) throws IOException {
        try (BufferedWriter buffwriter = new BufferedWriter(new FileWriter(CONTRACT_FILE_NAME1, true))) {
            StringBuilder contractLine = new StringBuilder();
            Vehicle vehicle = contract.getVehicleSold();

            if (contract instanceof SalesContract) {
                SalesContract sale = (SalesContract) contract;

                contractLine.append("SALE|").append(contract.getLocalDate()).append("|")
                        .append(contract.getCustomerName()).append("|")
                        .append(contract.getCustomerEmail()).append("|").append(vehicle.getVin())
                        .append("|").append(vehicle.getYear()).append("|")
                        .append(vehicle.getMake()).append("|").append(vehicle.getModel()).append("|")
                        .append(vehicle.getType()).append("|").append(vehicle.getColor())
                        .append("|").append(vehicle.getOdometer()).append("|")
                        .append(String.format("%.2f", vehicle.getPrice())).append("|")
                        .append(String.format("%.2f", sale.getSalesTaxAmount())).append("|")
                        .append(String.format("%.2f", sale.getRecordingFee())).append("|")

                        .append(String.format("%.2f", sale.getTotalPrice())).append("|")
                        .append(sale.isFinanced() ? "YES" : "NO").append("|")
                        .append(String.format("%.2f", sale.getMonthlyPayment()));
            } else if (contract instanceof LeaseContract) {
                LeaseContract lease = (LeaseContract) contract;

                contractLine.append("LEASE|").append(contract.getLocalDate()).append("|")
                        .append(contract.getCustomerName()).append("|")
                        .append(contract.getCustomerEmail()).append("|").append(vehicle.getVin())
                        .append("|").append(vehicle.getYear()).append("|")
                        .append(vehicle.getMake()).append("|").append(vehicle.getModel()).append("|")
                        .append(vehicle.getType()).append("|").append(vehicle.getColor())
                        .append("|").append(vehicle.getOdometer()).append("|")
                        .append(String.format("%.2f", vehicle.getPrice())).append("|")
                        .append(String.format("%.2f", lease.getSalesTaxAmount())).append("|")
                        .append(String.format("%.2f", lease.getRecordingFee())).append("|")

                        .append(String.format("%.2f", lease.getTotalPrice())).append("|")
                        .append(lease.isFinanced() ? "YES" : "NO").append("|")
                        .append(String.format("%.2f", lease.getMonthlyPayment()));
            }
            buffwriter.write(contractLine.toString());
            buffwriter.newLine();
        } catch (IOException e) {
            System.out.println("Error while writing to file. Try again with valid file name");
        }

    }

}
