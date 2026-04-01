package com.travel.location.dto;

import lombok.Builder;

@Builder
public record LocationResponseDTO(
    String cityName,
    String state,
    String country,
    Double latitude,
    Double longitude
) {

}
