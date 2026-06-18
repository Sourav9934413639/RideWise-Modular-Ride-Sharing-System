package com.example.ridewise.service;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.Location;
import com.example.ridewise.model.VehicleType;
import com.example.ridewise.repository.DriverRepository;
import com.example.ridewise.repository.InMemoryDriverRepository;

import java.util.Collections;
import java.util.List;

public class DriverService {
    private final DriverRepository driverRepository;
    private int nextId = 1;

    public DriverService() {
        this(new InMemoryDriverRepository());
    }

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Driver registerDriver(String name, Location currentLocation, VehicleType vehicleType) {
        validateName(name);
        Driver driver = new Driver("D" + nextId++, name.trim(), currentLocation, vehicleType);
        return driverRepository.save(driver);
    }

    public Driver getDriverById(String driverId) {
        return driverRepository.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found: " + driverId));
    }

    public void updateAvailability(String driverId, boolean available) {
        getDriverById(driverId).setAvailable(available);
    }

    public List<Driver> listAvailableDrivers() {
        return driverRepository.findAvailableDrivers();
    }

    public List<Driver> getAllDrivers() {
        return Collections.unmodifiableList(driverRepository.findAll());
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
    }
}
