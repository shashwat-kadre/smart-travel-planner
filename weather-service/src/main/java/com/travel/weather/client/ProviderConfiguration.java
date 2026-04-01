package com.travel.weather.client;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;


@Configuration
@ConfigurationProperties(prefix = "weather.api")
@Getter
@Setter
public class ProviderConfiguration {

    /**
     * Base URL of Weather API
     */
    @NotBlank(message = "Weather API base URL must be configured")
    private String baseUrl;

    /**
     * Endpoint path (e.g., /v1/forecast)
     */
    @NotBlank(message = "Weather API endpoint must be configured")
    private String endpoint;
}