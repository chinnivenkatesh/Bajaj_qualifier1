package com.example.bajajfinal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient webClient(EndpointProperties endpoints) {
        return WebClient.builder()
                .baseUrl(endpoints.base())
                .build();
    }
}
