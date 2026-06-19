package com.project.urlshortener.service.impl;

import com.project.urlshortener.dto.ShortenUrlRequest;
import com.project.urlshortener.dto.ShortenUrlResponse;
import com.project.urlshortener.dto.UrlStatsResponse;
import com.project.urlshortener.entity.ShortenedUrl;
import com.project.urlshortener.exception.UrlExpiredException;
import com.project.urlshortener.exception.UrlNotFoundException;
import com.project.urlshortener.repository.ShortenedUrlRepository;
import com.project.urlshortener.service.UrlService;
import com.project.urlshortener.util.ShortCodeGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final ShortenedUrlRepository repository;

    @Override
    public ShortenUrlResponse createShortUrl(ShortenUrlRequest request) {

        String shortCode;

        do {
            shortCode = ShortCodeGenerator.generateShortCode();
        } while (repository.existsByShortCode(shortCode));

        ShortenedUrl shortenedUrl = ShortenedUrl.builder()
                .originalUrl(request.getOriginalUrl())
                .shortCode(shortCode)
                .clickCount(0L)
                .createdAt(LocalDateTime.now())
                .expiryDate(request.getExpiryDate())
                .build();

        if(request.getExpiryDate() != null &&
                request.getExpiryDate().isBefore(LocalDateTime.now())){

            throw new IllegalArgumentException(
                    "Expiry date or time can not be in past"
            );
        }

        repository.save(shortenedUrl);

        return ShortenUrlResponse.builder()
                .originalUrl(shortenedUrl.getOriginalUrl())
                .shortCode(shortCode)
                .shortUrl("http://localhost:8080/" + shortCode)
                .expiryDate(shortenedUrl.getExpiryDate())
                .build();
    }

    @Override
    public String getOriginalUrl(String shortCode) {

        ShortenedUrl shortenedUrl = repository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new UrlNotFoundException(
                                "URL not found for short code: " + shortCode
                        ));

        System.out.println("Current Time : " + LocalDateTime.now());
        System.out.println("Expiry Time  : " + shortenedUrl.getExpiryDate());

        if(shortenedUrl.getExpiryDate() != null &&
            shortenedUrl.getExpiryDate().isBefore(LocalDateTime.now())){

            throw new UrlExpiredException(
                    "URL has expired"
            );
        }

        shortenedUrl.setClickCount(
                shortenedUrl.getClickCount() + 1
        );

        repository.save(shortenedUrl);

        return shortenedUrl.getOriginalUrl();
    }

    @Override
    public UrlStatsResponse getUrlStats(String shortCode) {

        ShortenedUrl shortenedUrl = repository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new UrlNotFoundException(
                                "URL not found for short code: " + shortCode
                        ));

        return UrlStatsResponse.builder()
                .shortCode(shortenedUrl.getShortCode())
                .originalUrl(shortenedUrl.getOriginalUrl())
                .clickCount(shortenedUrl.getClickCount())
                .createdAt(shortenedUrl.getCreatedAt())
                .expiryDate(shortenedUrl.getExpiryDate())
                .build();
    }
}