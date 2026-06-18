package com.example.ridewise.service;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.FareReceipt;
import com.example.ridewise.model.Ride;
import com.example.ridewise.model.RideStatus;
import com.example.ridewise.model.Rider;
import com.example.ridewise.repository.InMemoryRideRepository;
import com.example.ridewise.repository.RideRepository;
import com.example.ridewise.strategy.FareStrategy;
import com.example.ridewise.strategy.RideMatchingStrategy;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class RideService {
    private final RiderService riderService;
    private final DriverService driverService;
    private final RideRepository rideRepository;
    private final RideMatchingStrategy rideMatchingStrategy;
    private final FareStrategy fareStrategy;
    private int nextId = 1;

    public RideService(
            RiderService riderService,
            DriverService driverService,
            RideMatchingStrategy rideMatchingStrategy,
            FareStrategy fareStrategy
    ) {
        this(riderService, driverService, new InMemoryRideRepository(), rideMatchingStrategy, fareStrategy);
    }

    public RideService(
            RiderService riderService,
            DriverService driverService,
            RideRepository rideRepository,
            RideMatchingStrategy rideMatchingStrategy,
            FareStrategy fareStrategy
    ) {
        this.riderService = riderService;
        this.driverService = driverService;
        this.rideRepository = rideRepository;
        this.rideMatchingStrategy = rideMatchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(String riderId, double distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero.");
        }

        Rider rider = riderService.getRiderById(riderId);
        Ride ride = new Ride("RID" + nextId++, rider, distance);
        rideRepository.save(ride);

        Driver driver = rideMatchingStrategy.findDriver(rider, driverService.listAvailableDrivers());
        if (driver == null) {
            throw new IllegalStateException("No available driver found.");
        }

        ride.assignDriver(driver);
        driverService.updateAvailability(driver.getId(), false);
        return ride;
    }

    public FareReceipt completeRide(String rideId) {
        Ride ride = getRideById(rideId);
        if (ride.getStatus() != RideStatus.ASSIGNED) {
            throw new IllegalStateException("Only assigned rides can be completed.");
        }

        ride.setStatus(RideStatus.COMPLETED);
        Driver driver = ride.getDriver();
        driver.incrementCompletedRideCount();
        driverService.updateAvailability(driver.getId(), true);

        double amount = fareStrategy.calculateFare(ride);
        return new FareReceipt(ride.getId(), amount, LocalDateTime.now());
    }

    public void cancelRide(String rideId) {
        Ride ride = getRideById(rideId);
        if (ride.getStatus() == RideStatus.COMPLETED) {
            throw new IllegalStateException("Completed rides cannot be cancelled.");
        }

        if (ride.getDriver() != null) {
            driverService.updateAvailability(ride.getDriver().getId(), true);
        }
        ride.setStatus(RideStatus.CANCELLED);
    }

    public Ride getRideById(String rideId) {
        return rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found: " + rideId));
    }

    public List<Ride> getAllRides() {
        return Collections.unmodifiableList(rideRepository.findAll());
    }
}
