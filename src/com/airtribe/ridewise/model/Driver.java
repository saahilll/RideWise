package model;

public class Driver extends Person {
    private Location currentLocation;
    private boolean available;
    private VehicleType vehicleType;

    public Driver(String id, String name, Location currentLocation, VehicleType vehicleType) {
        super(id, name); // Satisfies DRY
        this.currentLocation = currentLocation;
        this.vehicleType = vehicleType;
        this.available = true; 
    }

    public Location getCurrentLocation() { return currentLocation; }
    public boolean isAvailable() { return available; }
    public VehicleType getVehicleType() { return vehicleType; }

    public void setAvailable(boolean available) { this.available = available; }
    public void setCurrentLocation(Location location) { this.currentLocation = location; }
}