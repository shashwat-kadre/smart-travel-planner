package com.travel.weather.controller;

import com.travel.weather.dto.WeatherResponseDTO;
import com.travel.weather.service.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/weather")
@RequiredArgsConstructor
@Slf4j
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping
    public ResponseEntity<WeatherResponseDTO> getWeather(
            @RequestParam("lat") double latitude,
            @RequestParam("lon") double longitude) {

        log.info("Weather API called | lat={} lon={}", latitude, longitude);

        WeatherResponseDTO response = weatherService.getWeather(latitude, longitude);

        return ResponseEntity.ok(response);
    }
}