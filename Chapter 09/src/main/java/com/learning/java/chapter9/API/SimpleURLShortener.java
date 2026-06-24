/**
 * Chapter 9: Web Scrapping & API Integration - API
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * URL Shortener API Implementation
 */
package com.learning.java.chapter9.API;

import java.util.HashMap;
import java.util.Map;

class SimpleURLShortener implements URLShortenerAPI {
    private final Map<String, String> urlDatabase = new HashMap<>();
    private static final String BASE_URL = "https://short.ly/";
    private int counter = 1;

    @Override
    public String shortenUrl(String originalUrl) {
        String shortUrl = BASE_URL + counter++;
        urlDatabase.put(shortUrl, originalUrl);
        return shortUrl;
    }

    @Override
    public String expandUrl(String shortUrl) {
        return urlDatabase.getOrDefault(shortUrl, "URL not found!");
    }
}

