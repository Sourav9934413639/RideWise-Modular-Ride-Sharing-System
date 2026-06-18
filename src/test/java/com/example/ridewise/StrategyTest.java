package com.example.ridewise;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.Location;
import com.example.ridewise.model.Ride;
import com.example.ridewise.model.Rider;
import com.example.ridewise.model.VehicleType;
import com.example.ridewise.strategy.DefaultFareStrategy;
import com.example.ridewise.strategy.LeastActiveDriverStrategy;
import com.example.ridewise.strategy.PeakHourFareStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StrategyTest {
    @Test
    void leastActiveStrategyChoosesDriverWithFewerCompletedRides() {
        Rider rider = new Rider("R1", "Aarav", new Location(0, 0));
        Driver activeDriver = new Driver("D1", "Active", new Location(1, 1), VehicleType.CAR);
        Driver lessActiveDriver = new Driver("D2", "Less Active", new Location(5, 5), VehicleType.AUTO);
        activeDriver.incrementCompletedRideCount();

        Driver selected = new LeastActiveDriverStrategy().findDriver(rider, List.of(activeDriver, lessActiveDriver));

        assertEquals("D2", selected.getId());
    }

    @Test
    void peakFareComposesDefaultFareWithMultiplier() {
        Ride ride = new Ride("RID1", new Rider("R1", "Ira", new Location(0, 0)), 10);

        assertEquals(150.0, new DefaultFareStrategy().calculateFare(ride));
        assertEquals(225.0, new PeakHourFareStrategy().calculateFare(ride));
    }
}
