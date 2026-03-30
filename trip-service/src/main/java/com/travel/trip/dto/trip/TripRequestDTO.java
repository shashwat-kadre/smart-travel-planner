package com.travel.trip.dto.trip;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record TripRequestDTO(

        @JsonProperty("UserId")
        Long userId,

        @JsonProperty("Source")
        String source,

        @JsonProperty("Destination")
        String destination
) {

}
