package com.example.uber.Service;

import com.example.uber.Model.Product;
import com.example.uber.Model.ProductResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class UberApiService {

    private final WebClient webClient;
    private final String accessToken;

    public UberApiService(WebClient uberWebClient, @Value("${uber.access-token}") String accessToken) {
        this.webClient = uberWebClient;
        this.accessToken = accessToken;
    }
    // Fetch available Uber products at a location
    public Mono<List<Product>> getAvailableProducts(double latitude, double longitude) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1.2/products")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .header(HttpHeaders.CONTENT_TYPE, "application/json")
                .retrieve()
                .bodyToMono(ProductResponse.class)
                .map(ProductResponse::getProducts);
    }

}
