package strategy;

import model.Driver;
import model.Rider;
import java.util.List;
import java.util.Optional;

public interface RideMatchingStrategy {
    Optional<Driver> findDriver(Rider rider, List<Driver> drivers);
}