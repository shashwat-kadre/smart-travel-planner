package gateway.dto;

import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Builder
@Jacksonized
public record AuthRequest(

        String username,
        String password
) {

}
