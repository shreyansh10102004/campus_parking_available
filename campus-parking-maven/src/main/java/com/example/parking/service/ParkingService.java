package com.example.parking.service;

import java.util.Optional;
import com.example.parking.dto.ZoneAvailability;

public interface ParkingService {
    Optional<ZoneAvailability> availability(long zoneId);
}
