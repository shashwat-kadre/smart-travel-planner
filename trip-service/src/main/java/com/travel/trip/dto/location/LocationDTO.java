package com.travel.trip.dto.location;

import lombok.Builder;

@Builder
public record LocationDTO (

        String cityName,
        String state,
        String country,
        Double latitude,
        Double longitude
){

}
