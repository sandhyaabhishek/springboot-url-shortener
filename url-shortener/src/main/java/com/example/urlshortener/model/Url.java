package com.example.urlshortener.model;

import jakarta.persistence.*;

// Entity annotation tells JPA this class maps to a database table
@Entity
public class Url {

    // Primary key of table
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Original long URL (example: https://google.com)
    private String originalUrl;

    // Short code generated for redirect (example: abc123)
    private String shortCode;

    // Getter for id
    public Long getId() {
        return id;
    }

    // Getter for original URL
    public String getOriginalUrl() {
        return originalUrl;
    }

    // Setter for original URL
    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    // Getter for short code
    public String getShortCode() {
        return shortCode;
    }

    // Setter for short code
    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }
}