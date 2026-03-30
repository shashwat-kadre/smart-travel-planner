package com.travel.trip.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record UserDTO(
        @JsonProperty("Name")
        String name,

        @JsonProperty("Email")
        String email
) {

}
