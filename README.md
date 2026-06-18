# RideWise

RideWise is a modular in-memory ride-sharing console application written in Java. It demonstrates object-oriented design, SOLID principles, and strategy-based composition for driver matching and fare calculation.

## Learning Objectives Covered

- SRP: `RiderService`, `DriverService`, `RideService`, and fare/matching strategy classes have focused responsibilities.
- OCP: new matching or fare algorithms can be added by implementing `RideMatchingStrategy` or `FareStrategy`.
- LSP: every strategy implementation is interchangeable through its interface.
- ISP: strategy interfaces are small and purpose-specific.
- DIP: `RideService` depends on abstractions for ride matching and fare calculation.
- DRY/KISS/YAGNI: the project uses simple in-memory collections and avoids unnecessary infrastructure.

## Features

- Register riders.
- Register drivers.
- Show available drivers.
- Request a ride.
- Match rides to drivers using a pluggable strategy.
- Calculate fare using a pluggable pricing strategy.
- Track ride statuses: `REQUESTED`, `ASSIGNED`, `COMPLETED`, and `CANCELLED`.
- Complete rides and generate fare receipts.

## Project Structure

```text
src/main/java/com/example/ridewise
|-- Main.java
|-- controller/
|-- model/
|-- repository/
|-- service/
|-- strategy/
|-- view/
```

## Architecture

RideWise follows MVC with a repository-backed service layer:

- Model: domain entities and enums in `model`.
- View: console input/output formatting in `view.ConsoleView`.
- Controller: menu use-case coordination in `controller`.
- Service: business rules in `service`.
- Repository: storage contracts and in-memory implementations in `repository`.

## Strategies

Ride matching:

- `NearestDriverStrategy`
- `LeastActiveDriverStrategy`

Fare calculation:

- `DefaultFareStrategy`
- `PeakHourFareStrategy`

`RideService` receives both strategies through its constructor, so changing algorithms does not require modifying the service.

## Requirements

- Java 17 or later
- Maven 3.8 or later

## Run

```bash
mvn test
mvn exec:java
```

If Maven is unavailable, open the project in IntelliJ IDEA or Eclipse as a Maven project and run `com.example.ridewise.Main`.

## Console Menu

The application supports:

1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit

## GitHub Submission

Create a GitHub repository, push this project, and submit the repository URL.
