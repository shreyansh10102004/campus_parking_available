package com.example.parking.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.parking.dto.ZoneAvailability;

@Service
public class ParkingServiceImpl implements ParkingService {


    private final Map<Long, ZoneAvailability> zones = new HashMap<>();

    public ParkingServiceImpl() {
        zones.put(1L, new ZoneAvailability(1L, 100, 40));
        zones.put(2L, new ZoneAvailability(2L, 50, 20));
        zones.put(3L, new ZoneAvailability(3L, 80, 0));
    }

    @Override
    public Optional<ZoneAvailability> availability(long zoneId) {
        return Optional.ofNullable(zones.get(zoneId));
    }
}
