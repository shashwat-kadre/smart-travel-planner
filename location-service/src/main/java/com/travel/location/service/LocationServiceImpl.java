package com.travel.location.service;

import static com.travel.common.CommonConstants.LOCATION_NOT_FOUND;
import static com.travel.location.constants.CommonConstants.ADDRESS;
import static com.travel.location.constants.CommonConstants.ADDRESS_VALUE;
import static com.travel.location.constants.CommonConstants.FORMAT;
import static com.travel.location.constants.CommonConstants.FORMAT_VALUE;
import static com.travel.location.constants.CommonConstants.LOCATION_SERVICE_FAILED;
import static com.travel.location.constants.CommonConstants.QUERY;

import com.fasterxml.jackson.databind.JsonNode;
import com.travel.common.exception.ExternalApiException;
import com.travel.common.exception.LocationNotFoundException;
import com.travel.location.config.ProviderConfiguration;
import com.travel.location.dto.LocationResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class LocationServiceImpl implements LocationService{

    private final RestClient restClient;
    private final ProviderConfiguration config;

    @Override
    public LocationResponseDTO fetchLocationDetails(String location) {

        log.info("Inside Location Service");

        JsonNode response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(config.getEndpoint())
                        .queryParam(QUERY, location)
                        .queryParam(FORMAT, FORMAT_VALUE)
                        .queryParam(ADDRESS, ADDRESS_VALUE)
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::isError, (req, res) -> {
                    throw new ExternalApiException(LOCATION_SERVICE_FAILED.concat(res.getStatusCode().toString()));
                })
                .body(JsonNode.class);

        log.info("Response from Nominatim Location API : {}",response);

        if (response == null || !response.isArray() || response.isEmpty()) {
            throw new LocationNotFoundException(LOCATION_NOT_FOUND.concat(location));
        }

        return parseResponse(response);
    }

    private LocationResponseDTO parseResponse(JsonNode response) {
        JsonNode first = response.get(0);
        JsonNode address = first.path("address");

        // Latitude & Longitude

        double lat = Double.parseDouble(first.path("lat").asText());
        double lon = Double.parseDouble(first.path("lon").asText());

        // Country
        String country = address.path("country").asText();

        // State
        String state = address.path("state").asText();

        // City
        String cityName = address.path("city").asText();
        if (cityName.isEmpty())
            cityName = address.path("town").asText();
        if (cityName.isEmpty())
            cityName = address.path("village").asText();
        if (cityName.isEmpty())
            cityName = address.path("state").asText(); // fallback for state input

        // Final fallback
        if (cityName.isEmpty()) {
            cityName = "Unknown";
        }
        if (state.isEmpty()) {
            state = "Unknown";
        }
        if (country.isEmpty()) {
            throw new LocationNotFoundException("Country not found for given location");
        }
        return new LocationResponseDTO(cityName, state, country,lat,lon);
    }
}
