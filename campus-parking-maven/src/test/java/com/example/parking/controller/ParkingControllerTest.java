package com.example.parking.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import com.example.parking.dto.ZoneAvailability;
import com.example.parking.service.ParkingService;

import static org.mockito.BDDMockito.given;

@WebMvcTest(ParkingController.class)
class ParkingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ParkingService parkingService;

    @Test
    void returns200WhenZoneExists() throws Exception {
        given(parkingService.availability(1L))
                .willReturn(Optional.of(new ZoneAvailability(1L, 100, 40)));

        mockMvc.perform(get("/parking/zones/1/availability"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.zoneId").value(1))
                .andExpect(jsonPath("$.total").value(100))
                .andExpect(jsonPath("$.free").value(40));
    }

    @Test
    void returns404WhenZoneDoesNotExist() throws Exception {
        given(parkingService.availability(99L))
                .willReturn(Optional.empty());

        mockMvc.perform(get("/parking/zones/99/availability"))
                .andExpect(status().isNotFound());
    }

    @Test
    void returns400ForNonPositiveZoneId() throws Exception {
        mockMvc.perform(get("/parking/zones/0/availability"))
                .andExpect(status().isBadRequest());
    }
}
