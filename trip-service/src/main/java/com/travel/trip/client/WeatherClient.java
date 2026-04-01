package com.travel.trip.client;

import com.travel.trip.dto.weather.WeatherDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "WEATHER-SERVICE")
public interface WeatherClient {

    @GetMapping("/api/v1/weather")
    WeatherDTO getWeather(
            @RequestParam("lat") double lat,
            @RequestParam("lon") double lon
    );
}
