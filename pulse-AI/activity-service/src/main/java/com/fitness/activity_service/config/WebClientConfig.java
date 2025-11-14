package com.fitness.activity_service.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

//    @Bean
//    @LoadBalanced
//    public WebClient.Builder webClientBuilder() {
//        return WebClient.builder();
//    }
//
//    @Bean
//    public WebClient userServiceWebClient(WebClient.Builder webClientBuilder) {
//        return webClientBuilder
////                .baseUrl("http://USER-SERVICE")
//                .baseUrl("http://localhost:8081")
//                .build();
//    }

@Bean
@LoadBalanced
public WebClient.Builder loadBalancedWebClientBuilder() {
    return WebClient.builder();
}

    // plain builder for direct host:port calls (e.g. "http://localhost:8081")
    @Bean
    public WebClient.Builder plainWebClientBuilder() {
        return WebClient.builder();
    }

    // use the plain builder for direct local user-service calls
    @Bean
    public WebClient userServiceWebClient(WebClient.Builder plainWebClientBuilder) {
        return plainWebClientBuilder
                .baseUrl("http://localhost:8081")
                .build();
    }
}
