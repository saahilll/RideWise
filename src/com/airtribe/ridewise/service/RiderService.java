package service;

import model.Rider;
import java.util.HashMap;
import java.util.Map;

public class RiderService {
    private Map<String, Rider> riders = new HashMap<>();

    public void registerRider(Rider rider) {
        riders.put(rider.getId(), rider);
    }

    public Rider getRider(String id) {
        return riders.get(id);
    }
}