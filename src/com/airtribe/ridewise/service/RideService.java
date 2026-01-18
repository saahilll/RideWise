package service;

import exception.NoDriverAvailableException;
import model.*;
import strategy.FareStrategy;
import strategy.RideMatchingStrategy;
import util.IdGenerator; 
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RideService {
    private RideMatchingStrategy matchingStrategy;
    private FareStrategy fareStrategy;
    private Map<String, Ride> rides = new HashMap<>(); // Stores ride history

    public RideService(RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(Rider rider, Location source, Location dest, DriverService driverService) throws NoDriverAvailableException {
        Ride ride = new Ride(IdGenerator.generateId("RIDE"), rider, source, dest);
        
        Optional<Driver> driverOpt = matchingStrategy.findDriver(rider, driverService.getAllDrivers());
        
        if (driverOpt.isEmpty()) {
            throw new NoDriverAvailableException("No drivers available nearby!");
        }

        Driver driver = driverOpt.get();
        driver.setAvailable(false);
        ride.setDriver(driver);
        ride.setStatus(RideStatus.ASSIGNED);
        
        // Save to history
        rides.put(ride.getId(), ride);
        
        return ride;
    }

    public FareReceipt completeRide(String rideId) {
        Ride ride = rides.get(rideId);
        
        if (ride == null) {
            System.out.println("Error: Ride not found.");
            return null;
        }

        if (ride.getStatus() != RideStatus.ASSIGNED) {
             System.out.println("Error: Ride is not in progress.");
             return null;
        }

        ride.setStatus(RideStatus.COMPLETED);
        ride.getDriver().setAvailable(true);
        
        double fare = fareStrategy.calculateFare(ride);
        ride.setFare(fare);
        
        return new FareReceipt(ride);
    }
    
    public Map<String, Ride> getAllRides() {
        return rides;
    }
}