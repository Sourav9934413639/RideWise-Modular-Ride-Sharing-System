package com.example.ridewise.repository;

import com.example.ridewise.model.Driver;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryDriverRepository implements DriverRepository {
    private final Map<String, Driver> drivers = new LinkedHashMap<>();

    @Override
    public Driver save(Driver driver) {
        drivers.put(driver.getId(), driver);
        return driver;
    }

    @Override
    public Optional<Driver> findById(String id) {
        return Optional.ofNullable(drivers.get(id));
    }

    @Override
    public List<Driver> findAll() {
        return new ArrayList<>(drivers.values());
    }

    @Override
    public List<Driver> findAvailableDrivers() {
        return drivers.values().stream()
                .filter(Driver::isAvailable)
                .toList();
    }
}
