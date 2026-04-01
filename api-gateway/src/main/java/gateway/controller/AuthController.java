package gateway.controller;

import gateway.dto.AuthRequest;
import gateway.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final WebClient.Builder webClientBuilder;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public Mono<String> login(@RequestBody AuthRequest request) {

        return webClientBuilder.build()
                .post()
                .uri("http://USER-SERVICE/api/v1/users/validate")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Boolean.class)
                .flatMap(valid -> {
                    if (Boolean.TRUE.equals(valid)) {
                        return Mono.just(jwtUtil.generateToken(request.username()));
                    } else {
                        return Mono.error(new RuntimeException("Invalid credentials"));
                    }
                });
    }
}