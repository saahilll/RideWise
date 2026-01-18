package service;

import model.Driver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverService {
    private Map<String, Driver> drivers = new HashMap<>();

    public void registerDriver(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public Driver getDriver(String id) {
        return drivers.get(id);
    }

    public List<Driver> getAllDrivers() {
        return new ArrayList<>(drivers.values());
    }
}