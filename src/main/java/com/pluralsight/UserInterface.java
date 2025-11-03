package com.pluralsight;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private Dealership dealership;
    private Scanner scanner;

    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    public void display() {
        chewsdayInnit();

        boolean mainRunning = true;
        mainRunning :
        while (mainRunning) {
            System.out.println("""
                1. Find vehicles within a price range
                2. Find vehicles by make/model
                3. Find vehicles by year range
                4. Find vehicles by color
                5. Find vehicles by mileage range
                6. Find vehicles by type(car, truck, SUV, van)
                7. List all vehicles
                8. Add a vehicle
                9. Remove a vehicle
                10. Quit Program
                """);
            try {
                byte userMainChoice = scanner.nextByte();
                switch (userMainChoice) {
                    case 1 -> {
                        getByPriceRange();
                    }
                    case 2 -> {
//                        getByMakeModel();
                    }
                    case 3 -> {
//                        getByYearRange();
                    }
                    case 4 -> {
//                        getByColor();
                    }
                    case 5 -> {
//                        getByMileageRange();
                    }
                    case 6 -> {
//                        getByType();
                    }
                    case 7 -> {
                        ListAllVehiclesInInventory();
                    }
                    case 8 -> {
//                        addVehicle();
                    }
                    case 9 -> {
//                        removeVehicle();
                    }
                    case 10 -> {
                        System.out.println("Thanks for using the Dealership program. Goodbye.");
                        mainRunning = false;
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number dummy...embarrassing");
            }
        }
    }

    private void ListAllVehiclesInInventory() {
        List<Vehicle> vehicles = dealership.getAllVehicles();

        if (vehicles != null && !vehicles.isEmpty()) {
            System.out.printf("%d vehicles found!\n", vehicles.size());
            for (Vehicle vehicle : vehicles) {
                System.out.println(vehicle + "\n");
            }
            System.out.println();
        } else {
            System.out.println("No vehicles found in your Inventory. Check the security cams");
        }
    }

    private Vehicle getByPriceRange() {
        List<Vehicle> vehicles = dealership.getAllVehicles();
        return (Vehicle) vehicles;
    }

    private void chewsdayInnit() {
        DealershipFileManager fileManager = new DealershipFileManager();
        this.dealership = fileManager.getDealership();

        if (dealership == null) {
            System.out.println("Dealership not found. Womp Womp");
        }
    }
}
