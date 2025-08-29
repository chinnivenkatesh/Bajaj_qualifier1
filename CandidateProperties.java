package com.example.bajajfinal.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.candidate")
public record CandidateProperties(String name, String regNo, String email) { }
