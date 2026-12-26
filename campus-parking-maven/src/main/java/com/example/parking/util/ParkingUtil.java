package com.example.parking.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ParkingUtil {

    private ParkingUtil() {
        // Utility class; do not create objects.
    }

    public static List<Integer> freeSpots(
            int capacity, List<Integer> occupied) {

        if (capacity < 0 || capacity > 100_000) {
            throw new IllegalArgumentException(
                    "Capacity must be between 0 and 100000");
        }

        if (occupied == null) {
            throw new IllegalArgumentException(
                    "Occupied list cannot be null");
        }

        Set<Integer> occupiedSet = new HashSet<>();

        for (Integer slot : occupied) {
            if (slot == null || slot < 1 || slot > capacity) {
                throw new IllegalArgumentException(
                        "Every occupied slot must be between 1 and capacity");
            }
            occupiedSet.add(slot);
        }

        List<Integer> freeSlots = new ArrayList<>();

        for (int slot = 1; slot <= capacity; slot++) {
            if (!occupiedSet.contains(slot)) {
                freeSlots.add(slot);
            }
        }

        return freeSlots;
    }
}
