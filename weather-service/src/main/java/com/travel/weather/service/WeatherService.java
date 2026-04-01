package com.travel.weather.service;

import com.travel.weather.dto.WeatherResponseDTO;

public interface WeatherService {

    /**
     * @param lat Latitude of the Location
     * @param lon Longitude of the Location
     * @return Weather related details for the given location
     */
    WeatherResponseDTO getWeather(double lat, double lon);
}
