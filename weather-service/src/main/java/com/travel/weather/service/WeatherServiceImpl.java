package com.travel.weather.service;

import static com.travel.weather.constants.CommonConstants.CURRENT_WEATHER;
import static com.travel.weather.constants.CommonConstants.CURRENT_WEATHER_FLAG;
import static com.travel.weather.constants.CommonConstants.LATITUDE;
import static com.travel.weather.constants.CommonConstants.LONGITUDE;
import static com.travel.weather.constants.CommonConstants.WEATHER_EMPTY_RESPONSE;

import com.fasterxml.jackson.databind.JsonNode;
import com.travel.common.exception.ExternalApiException;
import com.travel.weather.client.ProviderConfiguration;
import com.travel.weather.dto.WeatherResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class WeatherServiceImpl implements WeatherService {

    private final RestClient restClient;
    private final ProviderConfiguration config;

    @Override
    public WeatherResponseDTO getWeather(double lat, double lon) {

        log.info("Calling external Weather API | lat={} lon={}", lat, lon);

        JsonNode response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(config.getEndpoint())
                        .queryParam(LATITUDE, lat)
                        .queryParam(LONGITUDE, lon)
                        .queryParam(CURRENT_WEATHER, CURRENT_WEATHER_FLAG)
                        .build())
                .retrieve()
                .body(JsonNode.class);

        log.info("Weather API response: {}", response);
        return parseResponse(response);
    }

    private WeatherResponseDTO parseResponse(JsonNode response) {
        if (response == null || response.isEmpty()) {
            throw new ExternalApiException(WEATHER_EMPTY_RESPONSE);
        }
        JsonNode current = response.path("current_weather");
        Double temperature = current.path("temperature").asDouble();
        Double windSpeed = current.path("windspeed").asDouble();
        Integer weatherCode = current.path("weathercode").asInt();

        String condition = mapWeatherCode(weatherCode);

        return WeatherResponseDTO.builder()
                .temperature(temperature)
                .windSpeed(windSpeed)
                .condition(condition)
                .build();
    }

    private String mapWeatherCode(Integer code) {
        return switch (code) {
            case 0 -> "Clear Sky";
            case 1 -> "Mainly Clear";
            case 2 -> "Partly Cloudy";
            case 3 -> "Overcast";
            case 45, 48 -> "Fog";
            case 51, 53, 55 -> "Drizzle";
            case 61, 63, 65 -> "Rain";
            case 71, 73, 75 -> "Snow";
            case 95 -> "Thunderstorm";
            default -> "Unknown";
        };
    }
}