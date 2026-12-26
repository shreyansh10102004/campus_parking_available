package com.example.parking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.parking.dto.ZoneAvailability;
import com.example.parking.service.ParkingService;

@RestController
@RequestMapping("/parking/zones")
public class ParkingController {

    private final ParkingService parkingService;


    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @GetMapping("/{zoneId}/availability")
    public ResponseEntity<ZoneAvailability> getAvailability(
            @PathVariable long zoneId) {

        if (zoneId <= 0) {
            return ResponseEntity.badRequest().build();
        }

        return parkingService.availability(zoneId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
        
       
    }
}
