package com.example.ridewise.repository;

import com.example.ridewise.model.Driver;

import java.util.List;

public interface DriverRepository extends Repository<Driver> {
    List<Driver> findAvailableDrivers();
}
