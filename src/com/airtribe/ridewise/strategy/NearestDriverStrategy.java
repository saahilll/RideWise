package strategy;

import model.Driver;
import model.Rider;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestDriverStrategy implements RideMatchingStrategy {
    @Override
    public Optional<Driver> findDriver(Rider rider, List<Driver> drivers) {
        return drivers.stream()
                .filter(Driver::isAvailable)
                .min(Comparator.comparingDouble(d -> d.getCurrentLocation().distanceTo(rider.getLocation())));
    }
}