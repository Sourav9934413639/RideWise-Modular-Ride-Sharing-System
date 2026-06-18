package com.example.ridewise.strategy;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.Rider;

import java.util.Comparator;
import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        return drivers.stream()
                .filter(Driver::isAvailable)
                .min(Comparator.comparingDouble(driver ->
                        driver.getCurrentLocation().distanceTo(rider.getLocation())))
                .orElse(null);
    }
}
