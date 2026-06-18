package com.example.ridewise.repository;

import com.example.ridewise.model.Ride;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryRideRepository implements RideRepository {
    private final Map<String, Ride> rides = new LinkedHashMap<>();

    @Override
    public Ride save(Ride ride) {
        rides.put(ride.getId(), ride);
        return ride;
    }

    @Override
    public Optional<Ride> findById(String id) {
        return Optional.ofNullable(rides.get(id));
    }

    @Override
    public List<Ride> findAll() {
        return new ArrayList<>(rides.values());
    }
}
