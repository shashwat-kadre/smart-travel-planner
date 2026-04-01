package com.travel.trip.controller;

import com.travel.trip.dto.trip.TripRequestDTO;
import com.travel.trip.dto.trip.TripResponseDTO;
import com.travel.trip.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;

    @PostMapping
    public ResponseEntity<TripResponseDTO> createTrip(
            @RequestBody TripRequestDTO request) {

        return ResponseEntity.ok(tripService.createTrip(request));
    }

    @GetMapping("/{tripId}")
    public ResponseEntity<TripResponseDTO> fetchTripDetails(
            @PathVariable("tripId") Long tripId) {
        return ResponseEntity.ok(tripService.fetchTripDetails(tripId));
    }

}
