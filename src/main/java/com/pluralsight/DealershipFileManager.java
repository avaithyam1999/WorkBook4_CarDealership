package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DealershipFileManager {
    private static String FILE_NAME1 = "inventory.csv";

    public Dealership getDealership() {
        Dealership dealership = null;

        try(BufferedReader buffReader = new BufferedReader(new FileReader(FILE_NAME1));) {
            String firstLine = buffReader.readLine();
            if (firstLine != null) {
                dealership = splitCSVtoGetDealership(firstLine);

                String line;
                while ((line = buffReader.readLine()) != null) {
                    Vehicle vehicle = splitCSVtoGetVehicle(line);
                    dealership.addVehicle(vehicle);

                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return dealership;
    }

    public void saveDealership(Dealership dealership) {
        //
    }

    private static Dealership splitCSVtoGetDealership(String firstLine) {
        String[] infoSplitUp = firstLine.split("\\|");
        String name = infoSplitUp[0];
        String address = infoSplitUp[1];
        String phoneNumber = infoSplitUp[2];

        Dealership dealership = new Dealership(name, address, phoneNumber);
        return dealership;
    }

    private static Vehicle splitCSVtoGetVehicle(String line) {
        String[] vehicleInfoSplit = line.split("\\|");

        int vin = Integer.parseInt(vehicleInfoSplit[0]);
        int year = Integer.parseInt(vehicleInfoSplit[1]);
        String make = vehicleInfoSplit[2];
        String model = vehicleInfoSplit[3];
        String type = vehicleInfoSplit[4];
        String color = vehicleInfoSplit[5];
        int odometer = Integer.parseInt(vehicleInfoSplit[6]);
        double price = Double.parseDouble(vehicleInfoSplit[7]);

        Vehicle vehicle = new Vehicle(vin, year, make, model, type, color, odometer, price);
        return vehicle;
    }


}
