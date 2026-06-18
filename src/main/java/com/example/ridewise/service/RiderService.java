package com.example.ridewise.service;

import com.example.ridewise.model.Location;
import com.example.ridewise.model.Rider;
import com.example.ridewise.repository.InMemoryRiderRepository;
import com.example.ridewise.repository.RiderRepository;

import java.util.Collections;
import java.util.List;

public class RiderService {
    private final RiderRepository riderRepository;
    private int nextId = 1;

    public RiderService() {
        this(new InMemoryRiderRepository());
    }

    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    public Rider registerRider(String name, Location location) {
        validateName(name);
        Rider rider = new Rider("R" + nextId++, name.trim(), location);
        return riderRepository.save(rider);
    }

    public Rider getRiderById(String riderId) {
        return riderRepository.findById(riderId)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found: " + riderId));
    }

    public List<Rider> getAllRiders() {
        return Collections.unmodifiableList(riderRepository.findAll());
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
    }
}
