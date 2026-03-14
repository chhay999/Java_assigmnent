package tuktuk;

import java.time.LocalDate;

public class Trip {
    private int tripId;
    private int driverId;
    private LocalDate date;
    private double fare;
    private double fuelCost;
    private boolean viaApp;
    private double tip;

    public Trip(int tripId, int driverId, LocalDate date, double fare, double fuelCost,double tip, boolean viaApp) {
        this.tripId = tripId;
        this.driverId = driverId;
        this.date = date;
        this.fare = fare;
        this.fuelCost = fuelCost;
        this.viaApp = viaApp;
        this.tip = tip;
    }

    // Getters and Setters
    public int getTripId() { return tripId; }
    public int getDriverId() { return driverId; }
    public LocalDate getDate() { return date; }
    public double getFare() { return fare; }
    public double getFuelCost() { return fuelCost; }
    public boolean isViaApp() { return viaApp; }

    public void setFare(double fare) { this.fare = fare; }
    public void setFuelCost(double fuelCost) { this.fuelCost = fuelCost; }
    public void setViaApp(boolean viaApp) { this.viaApp = viaApp; }

    @Override
    public String toString() {
        return "Trip ID: " + tripId + ", Driver ID: " + driverId + ", Date: " + date +
                ", Fare: " + fare + ", Fuel: " + fuelCost + ", Via App: " + viaApp;
    }
}