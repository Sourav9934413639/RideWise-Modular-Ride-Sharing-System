package com.example.ridewise.controller;

import com.example.ridewise.model.Location;
import com.example.ridewise.model.Rider;
import com.example.ridewise.service.RiderService;

import java.util.List;

public class RiderController {
    private final RiderService riderService;

    public RiderController(RiderService riderService) {
        this.riderService = riderService;
    }

    public Rider addRider(String name, Location location) {
        return riderService.registerRider(name, location);
    }

    public Rider getRider(String riderId) {
        return riderService.getRiderById(riderId);
    }

    public List<Rider> getAllRiders() {
        return riderService.getAllRiders();
    }
}
