package com.learning.java.chapter9.WebScraping;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class BankOfEnglandCrawler {

    public static void main(String[] args) {
        try
        {
            // Set generous timeout due to analysis showing slow loading
            Document doc = Jsoup.connect("https://www.bankofengland.co.uk/markets/eligible-collateral")
                .timeout(10000)  // 10 seconds timeout
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .get();

            // Example: extract and print page title
            System.out.println("Page Title: " + doc.title());

            // Extract specific content — for example, the collateral table
            doc.select("table").forEach(table -> {
                System.out.println("\nTable found:");
                System.out.println(table.text());
            });

        } catch (Exception e) {
            System.err.println("Failed to crawl: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

