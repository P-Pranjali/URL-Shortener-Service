package com.project.urlshortener.controller;

import com.project.urlshortener.dto.ShortenUrlRequest;
import com.project.urlshortener.dto.ShortenUrlResponse;
import com.project.urlshortener.dto.UrlStatsResponse;
import com.project.urlshortener.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.net.URI;

@RestController
@RequestMapping("/api/urls")
@RequiredArgsConstructor
@Tag(
        name = "URL Shortener",
        description = "APIs for creating and managing shortened URLs"
)
public class UrlController {

    private final UrlService urlService;

    @Operation(
            summary = "Generate Short URL",
            description = "Creates a unique short URL for the provided original URL"
    )
    @PostMapping("/shorten")
    @ResponseStatus(HttpStatus.CREATED)
    public ShortenUrlResponse createShortUrl(
            @Valid @RequestBody ShortenUrlRequest request) {

        return urlService.createShortUrl(request);
    }
    @GetMapping("/{shortCode}/stats")
    public UrlStatsResponse getUrlStats(
            @PathVariable String shortCode) {

        return urlService.getUrlStats(shortCode);
    }
}