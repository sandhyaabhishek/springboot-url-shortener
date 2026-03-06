package com.example.urlshortener.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.urlshortener.model.Url;

// JpaRepository provides built-in database operations
// (save, findAll, delete, etc.)
public interface UrlRepository extends JpaRepository<Url, Long> {

    // Custom query method to find URL using shortCode
    Optional<Url> findByShortCode(String shortCode);

}