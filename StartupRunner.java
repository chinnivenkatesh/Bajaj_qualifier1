package com.example.bajajfinal;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import com.example.bajajfinal.dto.GenerateWebhookRequest;
import com.example.bajajfinal.dto.GenerateWebhookResponse;
import com.example.bajajfinal.config.EndpointProperties;
import com.example.bajajfinal.config.CandidateProperties;

@Component
public class StartupRunner {

    @Autowired
    private WebClient webClient;

    @Autowired
    private EndpointProperties endpointProperties;

    @Autowired
    private CandidateProperties candidateProperties;

    @EventListener(ApplicationReadyEvent.class)
    public void runOnStartup() {
        String generateWebhookUrl = endpointProperties.base() + endpointProperties.generate();
        GenerateWebhookRequest request = new GenerateWebhookRequest(
            candidateProperties.name(),
            candidateProperties.regNo(),
            candidateProperties.email()
        );

        GenerateWebhookResponse response = webClient.post()
                .uri(generateWebhookUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GenerateWebhookResponse.class)
                .block();

        if (response == null || response.webhook() == null || response.accessToken() == null) {
            System.err.println("Failed to get webhook or access token");
            return;
        }

        String webhookUrl = response.webhook();
        String accessToken = response.accessToken();

        // Step 2: Solve SQL problem (Question 2 for even regNo)
        String finalQuery = "SELECT department, AVG(salary) AS avg_salary FROM employees GROUP BY department HAVING AVG(salary) > 50000;"; // Replace with your actual solution

        webClient.post()
                .uri(webhookUrl)
                .header(HttpHeaders.AUTHORIZATION, accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new FinalQueryRequest(finalQuery))
                .retrieve()
                .bodyToMono(String.class)
                .doOnError(e -> System.err.println("Error submitting solution: " + e.getMessage()))
                .doOnSuccess(s -> System.out.println("Solution submitted successfully!"))
                .block();
    }

    static class FinalQueryRequest {
        private String finalQuery;
        public FinalQueryRequest(String finalQuery) { this.finalQuery = finalQuery; }
        public String getFinalQuery() { return finalQuery; }
        public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }
    }
}
