package com.project.urlshortener.service;

import com.project.urlshortener.dto.ShortenUrlRequest;
import com.project.urlshortener.dto.ShortenUrlResponse;
import com.project.urlshortener.dto.UrlStatsResponse;

public interface UrlService {

    ShortenUrlResponse createShortUrl(ShortenUrlRequest request);
    String getOriginalUrl(String shortCode);
    UrlStatsResponse getUrlStats(String shortCode);
}