package com.project.urlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShortenUrlRequest {

    @NotBlank(message = "Original URL is required")
    @Pattern(
            regexp = "^(https?|ftp)://.*$",
            message = "Please provide a valid URL"
    )
    private String originalUrl;

    private LocalDateTime expiryDate;
}
