package com.travel.user.dto;

import lombok.Builder;

@Builder
public record AuthRequest(
     String username,
     String password
) {

}
