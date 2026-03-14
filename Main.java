package tuktuk;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static IncomeManager manager = new IncomeManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addDriver(); break;
                case 2: viewDrivers(); break;
                case 3: updateDriver(); break;
                case 4: deleteDriver(); break;
                case 5: addTrip(); break;
                case 6: viewTrips(); break;
                case 7: updateTrip(); break;
                case 8: deleteTrip(); break;
                case 9: calculateDailyProfit(); break;
                case 10: exit = true; System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n==== Tuk-Tuk Income Management ====");
        System.out.println("1. Add Driver");
        System.out.println("2. View All Drivers");
        System.out.println("3. Update Driver");
        System.out.println("4. Delete Driver");
        System.out.println("5. Add Trip");
        System.out.println("6. View All Trips");
        System.out.println("7. Update Trip");
        System.out.println("8. Delete Trip");
        System.out.println("9. Calculate Daily Profit for Driver");
        System.out.println("10. Exit");
    }

    private static void addDriver() {
        System.out.print("Enter driver name: ");
        String name = scanner.nextLine();
        System.out.print("Enter vehicle number: ");
        String vehicle = scanner.nextLine();
        System.out.print("Enter contact: ");
        String contact = scanner.nextLine();
        manager.addDriver(name, vehicle, contact);
    }

    private static void viewDrivers() {
        manager.viewAllDrivers();
    }

    private static void updateDriver() {
        int id = readInt("Enter driver ID to update: ");
        System.out.print("Enter new name (leave blank to skip): ");
        String name = scanner.nextLine();
        System.out.print("Enter new vehicle number (leave blank to skip): ");
        String vehicle = scanner.nextLine();
        System.out.print("Enter new contact (leave blank to skip): ");
        String contact = scanner.nextLine();
        if (manager.updateDriver(id, name, vehicle, contact)) {
            System.out.println("Driver updated.");
        } else {
            System.out.println("Driver not found.");
        }
    }

    private static void deleteDriver() {
        int id = readInt("Enter driver ID to delete: ");
        if (manager.deleteDriver(id)) {
            System.out.println("Driver deleted.");
        } else {
            System.out.println("Driver not found.");
        }
    }

    private static void addTrip() {
        int driverId = readInt("Enter driver ID: ");
        LocalDate date = readDate("Enter trip date (yyyy-mm-dd): ");
        double fare = readDouble("Enter fare amount: ");
        double fuel = readDouble("Enter fuel cost: ");
        double tip = readDouble("Enter trip tip: ");
        boolean viaApp = readBoolean("Was trip via app? (true/false): ");
        manager.addTrip(driverId, date, fare, fuel,tip, viaApp);
    }

    private static void viewTrips() {
        manager.viewAllTrips();
    }

    private static void updateTrip() {
        int tripId = readInt("Enter trip ID to update: ");
        System.out.print("Enter new fare (or -1 to skip): ");
        double fare = readDouble("");
        if (fare == -1) fare = Double.NaN;
        System.out.print("Enter new fuel cost (or -1 to skip): ");
        double fuel = readDouble("");
        if (fuel == -1) fuel = Double.NaN;
        System.out.print("Enter new via app status (true/false or 'skip'): ");
        String viaStr = scanner.nextLine();
        Boolean via = null;
        if (!viaStr.equalsIgnoreCase("skip")) {
            via = Boolean.parseBoolean(viaStr);
        }
        Double fareObj = Double.isNaN(fare) ? null : fare;
        Double fuelObj = Double.isNaN(fuel) ? null : fuel;
        if (manager.updateTrip(tripId, fareObj, fuelObj, via)) {
            System.out.println("Trip updated.");
        } else {
            System.out.println("Trip not found.");
        }
    }

    private static void deleteTrip() {
        int tripId = readInt("Enter trip ID to delete: ");
        if (manager.deleteTrip(tripId)) {
            System.out.println("Trip deleted.");
        } else {
            System.out.println("Trip not found.");
        }
    }

    private static void calculateDailyProfit() {
        int driverId = readInt("Enter driver ID: ");
        LocalDate date = readDate("Enter date (yyyy-mm-dd): ");
        manager.calculateDailyProfit(driverId, date);
    }

    // Input helpers
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Invalid input. " + prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(String prompt) {
        if (!prompt.isEmpty()) System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Invalid input. " + prompt);
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return LocalDate.parse(line);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use yyyy-mm-dd.");
            }
        }
    }

    private static boolean readBoolean(String prompt) {
        System.out.print(prompt);
        while (true) {
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("true") || line.equals("false")) {
                return Boolean.parseBoolean(line);
            }
            System.out.print("Please enter true or false: ");
        }
    }
}