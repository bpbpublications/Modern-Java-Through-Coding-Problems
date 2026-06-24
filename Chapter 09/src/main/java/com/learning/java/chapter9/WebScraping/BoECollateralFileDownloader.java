/**
 * Chapter 9: Web Scrapping & API Integration - BOE
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Scraping Bank of England website to download the LevelA, LevelB and LevelC 
 * collateral files. JSoup technique is used. 
 * CSS selector with text matching - 
 * 		a selects anchor (<a>) tags
 * 		:containsOwn(...) matches elements containing the exact own text inside
 */
package com.learning.java.chapter9.WebScraping;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class BoECollateralFileDownloader {
	private static String pageUrl = "https://www.bankofengland.co.uk/markets/eligible-collateral";

    public static void main(String[] args) throws Exception {

    	/*
    	 * Fetch and parse the page
    	 * JSoup parses the HTML content into a Document object, 
    	 * which internally represents the entire HTML page as a DOM tree
    	 */
        Document doc = Jsoup.connect(pageUrl).timeout(15000).get();

        // Prepare file output dir
        String outputDir = "downloads/";
        Files.createDirectories(Paths.get(outputDir));

        // Pattern for Level A/B/C file links
        String[] levels = {"Level A", "Level B", "Level C"};
        
        for (String level : levels) {
            // Locate link using CSS selector with text matching
            Elements links = doc.select("a:containsOwn(" + level + " collateral eligible securities)");
            for (Element link : links) {
                String href = link.absUrl("href");
                String linkText = link.text().replaceAll("[^A-Za-z0-9]", "_");
                String extension = href.substring(href.lastIndexOf('.'));
                String filename = outputDir + linkText + extension;

                System.out.println("\nDownloading: " + link.text());
                System.out.println(" From : " + href);
                System.out.println(" File : " + filename);

                // Download and save the file
                downloadFile(href, filename);
            }
        }
    }

    // Download file using Java HttpClient
    static void downloadFile(String fileUrl, String destFile) throws IOException, InterruptedException {
        HttpClient httpclient = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(fileUrl))
                .header("User-Agent", "Mozilla/5.0 (compatible)")
                .build();

        HttpResponse<InputStream> response =
                httpclient.send(request, HttpResponse.BodyHandlers.ofInputStream());

        if (response.statusCode() == 200) {
            try (InputStream in = response.body()) {
                Files.copy(in, Paths.get(destFile));
            }
            System.out.println(" Downloaded to: " + destFile);
        } else {
            System.err.println("Failed to download " + fileUrl + " (HTTP " + response.statusCode() + ")");
        }
    }
}

