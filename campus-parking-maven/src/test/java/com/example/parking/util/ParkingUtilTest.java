package com.example.parking.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class ParkingUtilTest {

    @Test
    void returnsFreeSlotsAndIgnoresDuplicateOccupiedSlots() {
        assertEquals(
                List.of(2, 4, 6),
                ParkingUtil.freeSpots(6, List.of(1, 3, 3, 5))
        );
    }

    @Test
    void returnsEmptyListWhenAllSlotsAreOccupied() {
        assertEquals(
                List.of(),
                ParkingUtil.freeSpots(3, List.of(1, 2, 3))
        );
    }

    @Test
    void returnsAllSlotsWhenNoSlotIsOccupied() {
        assertEquals(
                List.of(1, 2, 3),
                ParkingUtil.freeSpots(3, List.of())
        );
    }

    @Test
    void rejectsInvalidOccupiedSlot() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ParkingUtil.freeSpots(3, List.of(1, 5))
        );
    }

    @Test
    void rejectsInvalidCapacity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ParkingUtil.freeSpots(100001, List.of())
        );
    }
}
