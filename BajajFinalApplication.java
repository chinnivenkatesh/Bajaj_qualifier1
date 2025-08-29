package com.example.bajajfinal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.example.bajajfinal.config.EndpointProperties;
import com.example.bajajfinal.config.CandidateProperties;

@SpringBootApplication
@EnableConfigurationProperties({EndpointProperties.class, CandidateProperties.class})
public class BajajFinalApplication {
    public static void main(String[] args) {
        SpringApplication.run(BajajFinalApplication.class, args);
    }
}
