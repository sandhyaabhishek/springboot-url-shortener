package com.example.urlshortener.service;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.urlshortener.model.Url;
import com.example.urlshortener.repository.UrlRepository;

// Service annotation marks this class as business logic layer
@Service
public class UrlService {

    // Repository object for database operations
    private final UrlRepository repository;

    // Constructor injection
    public UrlService(UrlRepository repository) {
        this.repository = repository;
    }

    // Method to shorten a long URL
    public String shortenUrl(String originalUrl) {

        // Generate random short code
        String shortCode = generateShortCode();

        // Create Url object
        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);

        // Save URL in database
        repository.save(url);

        // Return short code
        return shortCode;
    }

    // Method to retrieve original URL using short code
    public String getOriginalUrl(String code) {

        // Find URL by short code
        return repository.findByShortCode(code)
                .map(Url::getOriginalUrl)
                .orElseThrow(() -> new RuntimeException("URL not found"));
    }

    // Generate random 6-character short code
    private String generateShortCode() {

        // Characters used for generating code
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        Random random = new Random();
        StringBuilder code = new StringBuilder();

        // Generate 6 character code
        for (int i = 0; i < 6; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }

        return code.toString();
    }
}