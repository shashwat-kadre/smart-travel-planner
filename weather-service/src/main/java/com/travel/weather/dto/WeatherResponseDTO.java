package com.travel.weather.dto;

import lombok.Builder;

@Builder
public record WeatherResponseDTO(
        Double temperature,
        Double windSpeed,
        String condition
) {}
