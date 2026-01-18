package model;

public class FareReceipt {
    private String rideId;
    private double amount;
    private String driverName;

    public FareReceipt(Ride ride) {
        this.rideId = ride.getId();
        this.amount = ride.getFare();
        this.driverName = ride.getDriver().getName();
    }

    @Override
    public String toString() {
        return "Receipt [Ride: " + rideId + " | Fare: $" + amount + " | Driver: " + driverName + "]";
    }
}