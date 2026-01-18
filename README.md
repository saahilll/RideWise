# RideWise

RideWise is a console-based ride-sharing application allowing users to book rides, register as drivers, and manage ride history. It demonstrates Object-Oriented Design principles, particularly the **Strategy Pattern** for dynamic fare calculation and driver matching.

## Features

- **User Management**: Register Riders and Drivers.
- **Ride Booking**: Riders can request rides based on location.
- **Driver Matching**: Automatically finds the best suitable driver using configurable strategies (e.g., Nearest Driver).
- **Dynamic Pricing**: Calculates fares based on distance and demand (e.g., Default vs. Peak Hour pricing).
- **Ride History**: Track ride status (Requested, Assigned, Completed) and view receipts.

## Project Structure

The project is organized into the following packages:

- **`model`**: Core entities like `Rider`, `Driver`, `Ride`, `Location`, and `FareReceipt`.
- **`service`**: Business logic for managing users and rides (`RideService`, `DriverService`, `RiderService`).
- **`strategy`**: logic for algorithms.
    - `FareStrategy`: Interfaces and implementations for pricing (`DefaultFareStrategy`, `PeakHourFareStrategy`).
    - `RideMatchingStrategy`: Interfaces and implementations for finding drivers (`NearestDriverStrategy`, `LeastActiveDriverStrategy`).
- **`exception`**: Custom exceptions like `NoDriverAvailableException`.
- **`util`**: Utility classes (`IdGenerator`).
- **`Main.java`**: The entry point of the application, providing a CLI menu.

## Design Patterns

### Strategy Pattern
RideWise uses the Strategy Pattern to make algorithms interchangeable:
1.  **Fare Calculation**: `FareStrategy` allows switching between standard pricing and surge pricing without changing the core `RideService` logic.
2.  **Driver Matching**: `RideMatchingStrategy` allows different logic for assigning drivers (e.g., nearest driver vs. least active driver).

## How to Run

1.  **Compile the Project**:
    Navigate to the source directory and compile `Main.java`.
    ```bash
    cd src/com/airtribe/ridewise
    javac Main.java
    ```

2.  **Run the Application**:
    ```bash
    java Main
    ```

## Usage

Follow the on-screen menu to:
1.  **Add Rider**: Register a new user with a location.
2.  **Add Driver**: Register a driver with a vehicle type and location.
3.  **Request Ride**: Input your ID and destination to find a driver.
4.  **Complete Ride**: End a ride and generate a fare receipt.
