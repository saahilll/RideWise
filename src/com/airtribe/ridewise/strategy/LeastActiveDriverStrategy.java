package strategy;

import model.Driver;
import model.Rider;
import java.util.List;
import java.util.Optional;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {
    @Override
    public Optional<Driver> findDriver(Rider rider, List<Driver> drivers) {
        return drivers.stream().filter(Driver::isAvailable).findFirst(); // Simplified for MVP
    }
}