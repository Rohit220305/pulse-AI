package com.fitness.aiService.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class GeminiService {

    private final WebClient webClient;

    @Value("${gemini.api.url:}")
    private String geminiApiUrl;

    @Value("${gemini.api.key:}")
    private String geminiApiKey;

    public GeminiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public String getAnswer(String question) {
        Map<String, Object> requestBody = Map.of(
                "contents", new Object[] {
                        Map.of("parts", new Object[]{
                                Map.of("text", question)
                        })
                }
        );

        // build url safely: ensure api url is trimmed and API key added as query param
        String url = (geminiApiUrl == null) ? "" : geminiApiUrl.trim();
        String key = (geminiApiKey == null) ? "" : geminiApiKey.trim();

        if (url.isEmpty()) {
            throw new IllegalStateException("Gemini API URL is not configured (gemini.api.url)");
        }

        if (!key.isEmpty()) {
            if (url.contains("?")) {
                url = url + "&key=" + key;
            } else {
                url = url + "?key=" + key;
            }
        }

        String response = webClient.post()
                .uri(url)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return response;
    }
}
