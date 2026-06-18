package com.example.ridewise.controller;

import com.example.ridewise.model.FareReceipt;
import com.example.ridewise.model.Ride;
import com.example.ridewise.service.RideService;

import java.util.List;

public class RideController {
    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    public Ride requestRide(String riderId, double distance) {
        return rideService.requestRide(riderId, distance);
    }

    public FareReceipt completeRide(String rideId) {
        return rideService.completeRide(rideId);
    }

    public void cancelRide(String rideId) {
        rideService.cancelRide(rideId);
    }

    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }
}
