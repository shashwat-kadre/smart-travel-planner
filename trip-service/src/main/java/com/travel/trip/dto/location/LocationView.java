package com.travel.trip.dto.location;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.travel.trip.dto.weather.WeatherView;
import lombok.Builder;

@Builder
public record LocationView(

        @JsonProperty("CityName")
        String cityName,

        @JsonProperty("State")
        String state,

        @JsonProperty("Country")
        String country,

        @JsonProperty("Weather")
        WeatherView weather
) {
}
