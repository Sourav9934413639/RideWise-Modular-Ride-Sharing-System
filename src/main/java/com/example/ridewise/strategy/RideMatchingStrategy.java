package com.example.ridewise.strategy;

import com.example.ridewise.model.Driver;
import com.example.ridewise.model.Rider;

import java.util.List;

public interface RideMatchingStrategy {
    Driver findDriver(Rider rider, List<Driver> drivers);
}
