package com.travel.trip.service;

import static com.travel.common.CommonConstants.LOCATION_NOT_FOUND;
import static com.travel.common.CommonConstants.TRIP_CREATED_SUCCESSFULLY;
import static com.travel.common.CommonConstants.TRIP_FETCHED_SUCCESSFULLY;
import static com.travel.common.CommonConstants.TRIP_NOT_FOUND;
import static com.travel.common.CommonConstants.USER_NOT_FOUND;

import com.travel.common.exception.ExternalApiException;
import com.travel.common.exception.LocationNotFoundException;
import com.travel.common.exception.TripNotFoundException;
import com.travel.common.exception.UserNotFoundException;
import com.travel.trip.client.LocationClient;
import com.travel.trip.client.UserClient;
import com.travel.trip.client.WeatherClient;
import com.travel.trip.dto.location.LocationDTO;
import com.travel.trip.dto.location.LocationView;
import com.travel.trip.dto.trip.TripRequestDTO;
import com.travel.trip.dto.trip.TripResponseDTO;
import com.travel.trip.dto.user.UserDTO;
import com.travel.trip.dto.weather.WeatherDTO;
import com.travel.trip.dto.weather.WeatherView;
import com.travel.trip.entity.TripEntity;
import com.travel.trip.repository.TripRepository;
import feign.FeignException;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;
    private final UserClient userClient;
    private final LocationClient locationClient;
    private final WeatherClient weatherClient;

    @Override
    @Transactional
    public TripResponseDTO createTrip(TripRequestDTO request) {

        log.info("Creating trip | userId={} source={} destination={}",
                request.userId(), request.source(), request.destination());

        // Fetching User Details from USER-SERVICE
        UserDTO user =  fetchUser(request.userId());

        // Fetching Source Location Details from LOCATION-SERVICE
        LocationDTO source = fetchLocation(request.source());

        // Fetching Destination Location Details from LOCATION-SERVICE
        LocationDTO destination = fetchLocation(request.destination());

        // Fetching Weather and climate of the Source Location
        WeatherDTO sourceWeather = weatherClient.getWeather(source.latitude(), source.longitude());

        // Fetching Weather and climate of the Destination Location
        WeatherDTO destinationWeather = weatherClient.getWeather(destination.latitude(), destination.longitude());

        // Adding Trip Creation Time
        LocalDateTime now = LocalDateTime.now();

        TripEntity trip = tripRepository.save(
                TripEntity.builder()
                        .userId(request.userId())
                        .source(request.source())
                        .destination(request.destination())
                        .createdAt(now)
                        .build()
        );
        log.info("Trip created | tripId={} userId={} source={} destination={}",
                trip.getId(), request.userId(), request.source(), request.destination());

        return mapToTripResponse(user,source,destination,TRIP_CREATED_SUCCESSFULLY + trip.getId(),now,sourceWeather,destinationWeather);
    }

    @Override
    @Transactional(readOnly = true)
    public TripResponseDTO fetchTripDetails(Long tripId) {

        // 1. Trip fetch from DB
        TripEntity tripEntity = tripRepository.findById(tripId)
                .orElseThrow(() -> new TripNotFoundException(TRIP_NOT_FOUND.concat(
                        String.valueOf(tripId))));

        // 2. Call USER-SERVICE
        UserDTO user =  fetchUser(tripEntity.getUserId());

        // Fetching Source Location Details from LOCATION-SERVICE
        LocationDTO source = fetchLocation(tripEntity.getSource());

        // Fetching Destination Location Details from LOCATION-SERVICE
        LocationDTO destination = fetchLocation(tripEntity.getDestination());

        // Fetching Weather and climate of the Source Location
        WeatherDTO sourceWeather = weatherClient.getWeather(source.latitude(), source.longitude());

        // Fetching Weather and climate of the Destination Location
        WeatherDTO destinationWeather = weatherClient.getWeather(destination.latitude(), destination.longitude());


        log.info("Trip fetched | tripId={} userId={} source={} destination={} creation={}",
                tripEntity.getId(), tripEntity.getUserId(), tripEntity.getSource(), tripEntity.getDestination(),tripEntity.getCreatedAt());

        return mapToTripResponse(user,source,destination,TRIP_FETCHED_SUCCESSFULLY + tripEntity.getId(),tripEntity.getCreatedAt(),sourceWeather,destinationWeather);

    }

    private TripResponseDTO mapToTripResponse(UserDTO user, LocationDTO source, LocationDTO destination, String message, LocalDateTime time, WeatherDTO sourceWeather, WeatherDTO destWeather) {
        WeatherView sourceWeatherView = WeatherView.builder()
                .temperature(sourceWeather.temperature())
                .windSpeed(sourceWeather.windSpeed())
                .condition(sourceWeather.condition())
                .build();

        WeatherView destWeatherView = WeatherView.builder()
                .temperature(destWeather.temperature())
                .windSpeed(destWeather.windSpeed())
                .condition(destWeather.condition())
                .build();

        LocationView sourceView = LocationView.builder()
                .cityName(source.cityName())
                .state(source.state())
                .country(source.country())
                .weather(sourceWeatherView)   // 👈 attach here
                .build();

        LocationView destView = LocationView.builder()
                .cityName(destination.cityName())
                .state(destination.state())
                .country(destination.country())
                .weather(destWeatherView)
                .build();

        return new TripResponseDTO(
                user,
                sourceView,
                destView,
                message,
                time
        );
    }

    private UserDTO fetchUser(Long userId) {
        try {
            return userClient.getUser(userId);
        } catch (FeignException.NotFound ex) {
            throw new UserNotFoundException(USER_NOT_FOUND.concat(String.valueOf(userId)));
        } catch (FeignException ex) {
            throw new ExternalApiException("User service failed for userId: " + userId);
        }
    }

    private LocationDTO fetchLocation(String location) {
        try {
            return locationClient.getLocation(location);
        } catch (FeignException.NotFound ex) {
            throw new LocationNotFoundException(LOCATION_NOT_FOUND.concat(location));
        } catch (FeignException ex) {
            throw new ExternalApiException("Location service failed for: " + location);
        }
    }
}
