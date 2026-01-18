package model;

public class Ride {
    private String id;
    private Rider rider;
    private Driver driver; 
    private Location source;
    private Location destination;
    private RideStatus status;
    private Double fare;

    public Ride(String id, Rider rider, Location source, Location destination) {
        this.id = id;
        this.rider = rider;
        this.source = source;
        this.destination = destination;
        this.status = RideStatus.REQUESTED;
    }

    public String getId() { return id; }
    public Rider getRider() { return rider; }
    public Driver getDriver() { return driver; }
    public Location getSource() { return source; }
    public Location getDestination() { return destination; }
    public RideStatus getStatus() { return status; }
    public Double getFare() { return fare; }
    
    // Helper
    public double getDistance() { return source.distanceTo(destination); }

    public void setDriver(Driver driver) { this.driver = driver; }
    public void setStatus(RideStatus status) { this.status = status; }
    public void setFare(Double fare) { this.fare = fare; }
}