package com.example.ridewise;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.Location;
import com.example.ridewise.model.Ride;
import com.example.ridewise.model.Rider;
import com.example.ridewise.model.VehicleType;
import com.example.ridewise.repository.InMemoryDriverRepository;
import com.example.ridewise.repository.InMemoryRideRepository;
import com.example.ridewise.repository.InMemoryRiderRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositoryTest {
    @Test
    void riderRepositorySavesAndFindsRiders() {
        InMemoryRiderRepository repository = new InMemoryRiderRepository();
        Rider rider = new Rider("R1", "Nisha", new Location(2, 3));

        repository.save(rider);

        assertTrue(repository.findById("R1").isPresent());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void driverRepositoryListsOnlyAvailableDrivers() {
        InMemoryDriverRepository repository = new InMemoryDriverRepository();
        Driver availableDriver = new Driver("D1", "Kabir", new Location(0, 0), VehicleType.CAR);
        Driver unavailableDriver = new Driver("D2", "Meera", new Location(1, 1), VehicleType.AUTO);
        unavailableDriver.setAvailable(false);

        repository.save(availableDriver);
        repository.save(unavailableDriver);

        assertEquals(1, repository.findAvailableDrivers().size());
        assertEquals("D1", repository.findAvailableDrivers().get(0).getId());
    }

    @Test
    void rideRepositorySavesRideRequests() {
        InMemoryRideRepository repository = new InMemoryRideRepository();
        Ride ride = new Ride("RID1", new Rider("R1", "Asha", new Location(0, 0)), 8);

        repository.save(ride);

        assertEquals(ride, repository.findById("RID1").orElseThrow());
        assertEquals(1, repository.findAll().size());
    }
}
