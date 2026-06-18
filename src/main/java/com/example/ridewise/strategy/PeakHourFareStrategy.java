package com.example.ridewise.strategy;

import com.example.ridewise.model.Ride;

public class PeakHourFareStrategy implements FareStrategy {
    private static final double PEAK_MULTIPLIER = 1.5;
    private final FareStrategy baseStrategy;

    public PeakHourFareStrategy() {
        this(new DefaultFareStrategy());
    }

    public PeakHourFareStrategy(FareStrategy baseStrategy) {
        this.baseStrategy = baseStrategy;
    }

    @Override
    public double calculateFare(Ride ride) {
        return baseStrategy.calculateFare(ride) * PEAK_MULTIPLIER;
    }
}
