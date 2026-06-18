package com.example.ridewise.view;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.FareReceipt;
import com.example.ridewise.model.Location;
import com.example.ridewise.model.Ride;
import com.example.ridewise.model.Rider;
import com.example.ridewise.model.VehicleType;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void printMenu() {
        System.out.println();
        System.out.println("==== RideWise ====");
        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Rides");
        System.out.println("7. Exit");
    }

    public String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException exception) {
                printMessage("Please enter a whole number.");
            }
        }
    }

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException exception) {
                printMessage("Please enter a valid number.");
            }
        }
    }

    public Location readLocation(String label) {
        double x = readDouble(label + " X coordinate: ");
        double y = readDouble(label + " Y coordinate: ");
        return new Location(x, y);
    }

    public VehicleType readVehicleType() {
        while (true) {
            String value = readText("Vehicle type (BIKE/AUTO/CAR): ");
            try {
                return VehicleType.valueOf(value.trim().toUpperCase());
            } catch (IllegalArgumentException exception) {
                printMessage("Invalid vehicle type.");
            }
        }
    }

    public void showRider(Rider rider) {
        printMessage("Registered rider: " + rider);
    }

    public void showDriver(Driver driver) {
        printMessage("Registered driver: " + driver);
    }

    public void showDrivers(List<Driver> drivers) {
        if (drivers.isEmpty()) {
            printMessage("No available drivers.");
            return;
        }
        drivers.forEach(System.out::println);
    }

    public void showRide(Ride ride) {
        printMessage("Ride assigned: " + ride);
    }

    public void showReceipt(FareReceipt receipt) {
        printMessage("Ride completed. " + receipt);
    }

    public void showRides(List<Ride> rides) {
        if (rides.isEmpty()) {
            printMessage("No rides found.");
            return;
        }
        rides.forEach(System.out::println);
    }

    public void showError(String message) {
        printMessage("Error: " + message);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}
