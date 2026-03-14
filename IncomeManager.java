package tuktuk;

import java.time.LocalDate;
import java.util.*;

public class IncomeManager {
    private List<Driver> drivers = new ArrayList<>();
    private List<Trip> trips = new ArrayList<>();
    private int nextDriverId = 1;
    private int nextTripId = 1;

    // ---------- Driver CRUD ----------
    public void addDriver(String name, String vehicleNo, String contact) {
        Driver d = new Driver(nextDriverId++, name, vehicleNo, contact);
        drivers.add(d);
        System.out.println("Driver added: " + d);
    }

    public void viewAllDrivers() {
        if (drivers.isEmpty()) {
            System.out.println("No drivers found.");
        } else {
            drivers.forEach(System.out::println);
        }
    }

    public Driver findDriverById(int id) {
        return drivers.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }

    public boolean updateDriver(int id, String name, String vehicleNo, String contact) {
        Driver d = findDriverById(id);
        if (d == null) return false;
        if (name != null && !name.trim().isEmpty()) d.setName(name);
        if (vehicleNo != null && !vehicleNo.trim().isEmpty()) d.setVehicleNo(vehicleNo);
        if (contact != null && !contact.trim().isEmpty()) d.setContact(contact);
        return true;
    }

    public boolean deleteDriver(int id) {
        return drivers.removeIf(d -> d.getId() == id);
    }

    // ---------- Trip CRUD ----------
    public void addTrip(int driverId, LocalDate date, double fare, double fuelCost, double tip,boolean viaApp) {
        if (findDriverById(driverId) == null) {
            System.out.println("Driver not found. Trip not added.");
            return;
        }
        Trip t = new Trip(nextTripId++, driverId, date, fare, fuelCost, tip , viaApp);
        trips.add(t);
        System.out.println("Trip added: " + t);
    }

    public void viewAllTrips() {
        if (trips.isEmpty()) {
            System.out.println("No trips recorded.");
        } else {
            trips.forEach(System.out::println);
        }
    }
    public List<Trip> getTripsByDriverAndDate(int driverId, LocalDate date) {
        List<Trip> result = new ArrayList<>();
        for (Trip t : trips) {
            if (t.getDriverId() == driverId && t.getDate().equals(date)) {
                result.add(t);
            }
        }
        return result;
    }
    public boolean updateTrip(int tripId, Double fare, Double fuelCost, Boolean viaApp) {
        Trip t = trips.stream().filter(tr -> tr.getTripId() == tripId).findFirst().orElse(null);
        if (t == null) return false;
        if (fare != null) t.setFare(fare);
        if (fuelCost != null) t.setFuelCost(fuelCost);
        if (viaApp != null) t.setViaApp(viaApp);
        return true;
    }
    public boolean deleteTrip(int tripId) {
        return trips.removeIf(t -> t.getTripId() == tripId);
    }
    // ---------- Daily Income Calculation ----------
    public void calculateDailyProfit(int driverId, LocalDate date) {
        Driver driver = findDriverById(driverId);
        if (driver == null) {
            System.out.println("Driver not found.");
            return;
        }
        List<Trip> tripsForDay = getTripsByDriverAndDate(driverId, date);
        if (tripsForDay.isEmpty()) {
            System.out.println("No trips recorded for this driver on " + date);
            return;
        }

        double totalIncome = 0.0;
        double totalFuel = 0.0;
        double totalCommission = 0.0;
        final double COMMISSION_RATE = 0.10; // 10%

        for (Trip t : tripsForDay) {
            totalIncome += t.getFare();
            totalFuel += t.getFuelCost();

            if (t.isViaApp()) {
                totalCommission += t.getFare() * COMMISSION_RATE;
            }
        }

        double netProfit = totalIncome + tip - totalFuel - totalCommission;

        System.out.println("\n--- Daily Profit Report for Driver: " + driver.getName() + " ---");
        System.out.println("Date: " + date);
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Fuel Expense: " + totalFuel);
        System.out.println("Platform Commission: " + totalCommission);
        System.out.println("Net Profit: " + netProfit);
        System.out.println("----------------------------------------\n");
    }
}