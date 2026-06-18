package com.example.ridewise.strategy;

import com.example.ridewise.model.Ride;

public interface FareStrategy {
    double calculateFare(Ride ride);
}
