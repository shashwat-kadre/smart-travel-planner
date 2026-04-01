package com.travel.trip.dto.weather;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record WeatherView(
        @JsonProperty("Temperature")
        Double temperature,

        @JsonProperty("WindSpeed")
        Double windSpeed,

        @JsonProperty("Condition")
        String condition
) {

}