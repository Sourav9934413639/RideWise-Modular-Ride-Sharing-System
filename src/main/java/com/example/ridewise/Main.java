package com.example.ridewise;

import com.example.ridewise.controller.DriverController;
import com.example.ridewise.controller.RideController;
import com.example.ridewise.controller.RiderController;
import com.example.ridewise.service.DriverService;
import com.example.ridewise.service.RideService;
import com.example.ridewise.service.RiderService;
import com.example.ridewise.strategy.DefaultFareStrategy;
import com.example.ridewise.strategy.NearestDriverStrategy;
import com.example.ridewise.view.ConsoleView;

import java.util.Scanner;

public class Main {
    private final ConsoleView view = new ConsoleView(new Scanner(System.in));
    private final RiderService riderService = new RiderService();
    private final DriverService driverService = new DriverService();
    private final RideService rideService = new RideService(
            riderService,
            driverService,
            new NearestDriverStrategy(),
            new DefaultFareStrategy()
    );
    private final RiderController riderController = new RiderController(riderService);
    private final DriverController driverController = new DriverController(driverService);
    private final RideController rideController = new RideController(rideService);

    public static void main(String[] args) {
        new Main().start();
    }

    private void start() {
        boolean running = true;
        while (running) {
            view.printMenu();
            int choice = view.readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addRider();
                    case 2 -> addDriver();
                    case 3 -> viewAvailableDrivers();
                    case 4 -> requestRide();
                    case 5 -> completeRide();
                    case 6 -> viewRides();
                    case 7 -> {
                        view.printMessage("Thank you for using RideWise.");
                        running = false;
                    }
                    default -> view.printMessage("Please choose a valid menu option.");
                }
            } catch (IllegalArgumentException | IllegalStateException exception) {
                view.showError(exception.getMessage());
            }
        }
    }

    private void addRider() {
        String name = view.readText("Rider name: ");
        view.showRider(riderController.addRider(name, view.readLocation("Rider location")));
    }

    private void addDriver() {
        String name = view.readText("Driver name: ");
        view.showDriver(driverController.addDriver(name, view.readLocation("Driver location"), view.readVehicleType()));
    }

    private void viewAvailableDrivers() {
        view.showDrivers(driverController.getAvailableDrivers());
    }

    private void requestRide() {
        String riderId = view.readText("Rider ID: ");
        double distance = view.readDouble("Ride distance in km: ");
        view.showRide(rideController.requestRide(riderId, distance));
    }

    private void completeRide() {
        String rideId = view.readText("Ride ID: ");
        view.showReceipt(rideController.completeRide(rideId));
    }

    private void viewRides() {
        view.showRides(rideController.getAllRides());
    }
}
