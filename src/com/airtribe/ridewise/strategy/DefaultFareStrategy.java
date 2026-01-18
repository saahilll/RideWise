package strategy;

import model.Ride;

public class DefaultFareStrategy implements FareStrategy {
    @Override
    public double calculateFare(Ride ride) {
        return Math.max(ride.getDistance() * 10.0, 25.0);
    }
}