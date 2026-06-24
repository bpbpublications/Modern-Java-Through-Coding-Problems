/**
 * Chapter 9: Web Scrapping & API Integration - API
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run URL Shortener API Implementation
 */
package com.learning.java.chapter9.API;

public class RunURLShortener {
    public static void main(String[] args) {
        URLShortenerAPI urlShortener = new SimpleURLShortener();
        
        // Demo URLs
        String[] urls = {
            "https://openai.com/research/",
            "https://github.com/",
            "https://docs.oracle.com/en/java/javase/17/",
            "https://www.imdb.com/title/tt4154796/"
        };

        System.out.println("******** URL Shortening Demo ********");
        
        // Shorten multiple URLs
        for (String originalUrl : urls) {
            String shortUrl = urlShortener.shortenUrl(originalUrl);
            System.out.println("Original : " + originalUrl);
            System.out.println("Shortened: " + shortUrl);
            System.out.println("-----------------------------------------------");
        }
        System.out.println("\n******** Expanding Demo ********");
        // Expand all short URLs again
        String testShortUrl1 = "https://short.ly/1";
        String testShortUrl2 = "https://short.ly/3";
        String invalidUrl = "https://short.ly/999"; // not stored

        System.out.println(testShortUrl1 + " -> " + urlShortener.expandUrl(testShortUrl1));
        System.out.println(testShortUrl2 + " -> " + urlShortener.expandUrl(testShortUrl2));
        System.out.println(invalidUrl + " -> " + urlShortener.expandUrl(invalidUrl));
    }
}
