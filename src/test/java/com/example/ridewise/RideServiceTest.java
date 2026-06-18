package com.example.ridewise;

import com.example.ridewise.model.Location;
import com.example.ridewise.model.Ride;
import com.example.ridewise.model.RideStatus;
import com.example.ridewise.model.VehicleType;
import com.example.ridewise.service.DriverService;
import com.example.ridewise.service.RideService;
import com.example.ridewise.service.RiderService;
import com.example.ridewise.strategy.DefaultFareStrategy;
import com.example.ridewise.strategy.NearestDriverStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RideServiceTest {
    @Test
    void requestsRideAssignsNearestDriverAndCompletesRide() {
        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();
        RideService rideService = new RideService(
                riderService,
                driverService,
                new NearestDriverStrategy(),
                new DefaultFareStrategy()
        );

        String riderId = riderService.registerRider("Anaya", new Location(0, 0)).getId();
        String farDriverId = driverService.registerDriver("Far Driver", new Location(10, 10), VehicleType.CAR).getId();
        String nearDriverId = driverService.registerDriver("Near Driver", new Location(1, 1), VehicleType.AUTO).getId();

        Ride ride = rideService.requestRide(riderId, 5);

        assertEquals(RideStatus.ASSIGNED, ride.getStatus());
        assertEquals(nearDriverId, ride.getDriver().getId());
        assertFalse(driverService.getDriverById(nearDriverId).isAvailable());
        assertTrue(driverService.getDriverById(farDriverId).isAvailable());

        assertEquals(90.0, rideService.completeRide(ride.getId()).getAmount());
        assertEquals(RideStatus.COMPLETED, ride.getStatus());
        assertTrue(driverService.getDriverById(nearDriverId).isAvailable());
    }
}
