package com.travel.trip.dto.weather;

import lombok.Builder;

@Builder
public record WeatherDTO(
        Double temperature,
        Double windSpeed,
        String condition
) {}