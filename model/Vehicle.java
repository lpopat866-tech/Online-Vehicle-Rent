package model;

public class Vehicle {
    private String name;
    private String type;
    private double pricePerDay;

    // Constructor
    public Vehicle(String name, String type, double pricePerDay) {
        this.name = name;
        this.type = type;
        this.pricePerDay = pricePerDay;
    }

    // Overloaded Constructor (default price)
    public Vehicle(String name, String type) {
        this.name = name;
        this.type = type;
        this.pricePerDay = 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    // Setter
    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    // Method to update vehicle info
    public void updateVehicle(String name, String type, double pricePerDay) {
        this.name = name;
        this.type = type;
        this.pricePerDay = pricePerDay;
    }

    // Utility method
    public String getDetails() {
        return name + " - " + type + " - " + pricePerDay;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}