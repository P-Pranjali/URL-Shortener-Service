package com.project.urlshortener.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ShortenUrlResponse {

    private String originalUrl;
    private String shortCode;
    private String shortUrl;
    private LocalDateTime expiryDate;
}