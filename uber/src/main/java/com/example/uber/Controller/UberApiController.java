package com.example.uber.Controller;

import com.example.uber.Model.Product;
import com.example.uber.Service.UberApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/Api/uber")
public class UberApiController {

    private final UberApiService uberApiService;

    @Autowired
    public UberApiController(UberApiService uberApiService) {
        this.uberApiService = uberApiService;
    }

    // Get available Uber products
    @GetMapping("/products")
    public Mono<List<Product>> getProducts(@RequestParam double latitude, @RequestParam double longitude) {
        return uberApiService.getAvailableProducts(latitude, longitude);
    }

}
