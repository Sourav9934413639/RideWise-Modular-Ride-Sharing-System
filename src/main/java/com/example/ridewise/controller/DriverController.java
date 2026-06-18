package com.example.ridewise.controller;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.Location;
import com.example.ridewise.model.VehicleType;
import com.example.ridewise.service.DriverService;

import java.util.List;

public class DriverController {
    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    public Driver addDriver(String name, Location location, VehicleType vehicleType) {
        return driverService.registerDriver(name, location, vehicleType);
    }

    public void updateAvailability(String driverId, boolean available) {
        driverService.updateAvailability(driverId, available);
    }

    public List<Driver> getAvailableDrivers() {
        return driverService.listAvailableDrivers();
    }
}
