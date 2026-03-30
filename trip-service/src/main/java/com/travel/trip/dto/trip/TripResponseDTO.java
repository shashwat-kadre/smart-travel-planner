package com.travel.trip.dto.trip;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.travel.trip.dto.location.LocationView;
import com.travel.trip.dto.user.UserDTO;
import java.time.LocalDateTime;
import lombok.Builder;

@Builder
public record TripResponseDTO(

        @JsonProperty("UserDetails")
        UserDTO userDTO,

        @JsonProperty("Source")
        LocationView source,

        @JsonProperty("Destination")
        LocationView destination,

        @JsonProperty("Message")
        String message,

        @JsonProperty("CreationDate")
        LocalDateTime createdAt
) {
}