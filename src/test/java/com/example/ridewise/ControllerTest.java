package com.example.ridewise;

import com.example.ridewise.controller.DriverController;
import com.example.ridewise.controller.RideController;
import com.example.ridewise.controller.RiderController;
import com.example.ridewise.model.Location;
import com.example.ridewise.model.Ride;
import com.example.ridewise.model.RideStatus;
import com.example.ridewise.model.VehicleType;
import com.example.ridewise.repository.InMemoryDriverRepository;
import com.example.ridewise.repository.InMemoryRideRepository;
import com.example.ridewise.repository.InMemoryRiderRepository;
import com.example.ridewise.service.DriverService;
import com.example.ridewise.service.RideService;
import com.example.ridewise.service.RiderService;
import com.example.ridewise.strategy.DefaultFareStrategy;
import com.example.ridewise.strategy.NearestDriverStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ControllerTest {
    @Test
    void controllersCoordinateRideWorkflowThroughServices() {
        RiderService riderService = new RiderService(new InMemoryRiderRepository());
        DriverService driverService = new DriverService(new InMemoryDriverRepository());
        RideService rideService = new RideService(
                riderService,
                driverService,
                new InMemoryRideRepository(),
                new NearestDriverStrategy(),
                new DefaultFareStrategy()
        );
        RiderController riderController = new RiderController(riderService);
        DriverController driverController = new DriverController(driverService);
        RideController rideController = new RideController(rideService);

        String riderId = riderController.addRider("Rahul", new Location(0, 0)).getId();
        driverController.addDriver("Diya", new Location(1, 1), VehicleType.CAR);

        Ride ride = rideController.requestRide(riderId, 4);

        assertEquals(RideStatus.ASSIGNED, ride.getStatus());
        assertEquals(78.0, rideController.completeRide(ride.getId()).getAmount());
        assertEquals(RideStatus.COMPLETED, ride.getStatus());
    }
}
