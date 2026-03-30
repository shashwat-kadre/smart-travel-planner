package com.travel.location.controller;

import com.travel.location.dto.LocationResponseDTO;
import com.travel.location.service.LocationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/locations")
public class LocationController {

    private final LocationService locationService;

    @GetMapping
    public ResponseEntity<LocationResponseDTO> fetchLocationDetails(
            @RequestParam("location") String location) {
        log.info("Inside Location Controller");
        LocationResponseDTO dto = locationService.fetchLocationDetails(location);
        return ResponseEntity.ok(dto);
    }
}
