package com.travel.location.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "location.api")
@Getter
@Setter
public class ProviderConfiguration {

    private String baseUrl;
    private String userAgent;
    private String userAgentHeader;
    private String endpoint;
}