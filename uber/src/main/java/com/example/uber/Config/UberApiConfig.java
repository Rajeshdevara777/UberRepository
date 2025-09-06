package com.example.uber.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class UberApiConfig {

    @Value("${uber.api.base-url}")
    private String apiBaseUrl;

    @Bean
    public WebClient uberWebClient() {
        return WebClient.builder()
                .baseUrl(apiBaseUrl)
                .build();
    }
}
