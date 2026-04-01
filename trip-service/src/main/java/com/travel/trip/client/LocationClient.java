package com.travel.trip.client;


import com.travel.trip.dto.location.LocationDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "LOCATION-SERVICE")
public interface LocationClient {

    @GetMapping("/api/v1/locations")
    LocationDTO getLocation(
            @RequestParam("location") String location);
}