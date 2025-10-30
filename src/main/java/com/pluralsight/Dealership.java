package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Dealership {
    private String name;
    private String address;
    private String phone;
    private ArrayList<Vehicle> inventory;

    public Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.inventory = new ArrayList<>();
    }


    public List<Vehicle> getVehiclesByPrice(double minPrice, double maxPrice) {
        return null;
    }

    public List<Vehicle> getGetVehicleByMakeModel(String make, String model) {
        return null;
    }

    public List<Vehicle> getVehicleByYear(int minYear, int maxYear) {
        return null;
    }

    public List<Vehicle> getVehicleByColor() {
        return null;
    }

    public List<Vehicle> getVehicleByMileage() {
        return null;
    }

    public List<Vehicle> getVehicleByType() {
        return null;
    }

    public List<Vehicle> getAllVehicles() {
        return inventory;
    }

    public void addVehicle(Vehicle vehicle) {
        inventory.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        inventory.remove(vehicle);
    }

    //Getters and Setters

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
