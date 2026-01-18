package model;

public class Rider extends Person {
    private Location location;

    public Rider(String id, String name, Location location) {
        super(id, name); // Satisfies DRY
        this.location = location;
    }

    public Location getLocation() { return location; }
    
    public void setLocation(Location location) {
        this.location = location;
    }
}