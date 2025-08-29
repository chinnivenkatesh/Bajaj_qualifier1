package com.example.bajajfinal.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "endpoints")
public record EndpointProperties(String base, String generate) { }
