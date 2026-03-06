package com.example.urlshortener.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import com.example.urlshortener.service.UrlService;

// REST controller handles HTTP requests
@RestController
public class UrlController {

    private final UrlService service;

    // Constructor injection
    public UrlController(UrlService service) {
        this.service = service;
    }

    // API to shorten URL
    @PostMapping("/shorten")
    public Map<String, String> shorten(@RequestBody Map<String, String> request) {

        // Get original URL from request body
        String originalUrl = request.get("url");

        // Generate short code
        String shortCode = service.shortenUrl(originalUrl);

        // Return short URL
        return Map.of(
                "shortUrl", "http://localhost:8080/" + shortCode
        );
    }

    // Redirect API
    @GetMapping("/{code}")
    public RedirectView redirect(@PathVariable String code) {

        // Get original URL using short code
        String originalUrl = service.getOriginalUrl(code);

        // Redirect to original URL
        return new RedirectView(originalUrl);
    }
}