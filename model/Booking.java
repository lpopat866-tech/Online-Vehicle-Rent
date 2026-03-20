package model;

public class Booking {
    private String vehicle;
    private int days;
    private double pricePerDay;

    // Constructor
    public Booking(String vehicle, int days, double pricePerDay) {
        this.vehicle = vehicle;
        this.days = days;
        this.pricePerDay = pricePerDay;
    }

    // Overloaded Constructor (without price)
    public Booking(String vehicle, int days) {
        this.vehicle = vehicle;
        this.days = days;
        this.pricePerDay = 0;
    }

    // Getters
    public String getVehicle() {
        return vehicle;
    }

    public int getDays() {
        return days;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    // Setter
    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    // Method to calculate total cost
    public double calculateTotalCost() {
        return days * pricePerDay;
    }

    // Method to update booking days
    public void updateDays(int days) {
        this.days = days;
    }

    @Override
    public String toString() {
        return vehicle + " | Days: " + days + " | Total: " + calculateTotalCost();
    }
}