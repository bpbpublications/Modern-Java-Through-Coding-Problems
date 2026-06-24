/**
 * Chapter 9: Web Scrapping & API Integration - YouTub web Crawling
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Website Analyzer
 * Steps
 * 1. Open Channel -> https://www.youtube.com/@FunTime4Kids
 * 2. Display generic information about website
 * 3. Retrieve No. of subscribers and videos 
 * 4. Click on Playlist (if available)
 * 		Retrieve name of all list available
 */
package com.learning.java.chapter9.WebScraping;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class YouTubeCrawlWithPlaywright {
	private static String pageUrl    = "https://www.youtube.com/@FunTime4Kids";
	private static String notFoundMsg = "Not found: Website may have changed";
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) 
        {
            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(true)
            );
            // 1. Navigate given website
            Page page = browser.newPage();
            page.navigate(pageUrl);
            System.out.println("Opening browser " + pageUrl);
            
            // 2. Display generic website information
            displayWebsiteInfo(page);

            // Step 3: Get no. of subscribers and videos
            // Wait for and extract subscriber count 
            System.out.println("\n---- Subscribers & Videos Information ----");
            String subscriberSelector = "span.yt-core-attributed-string:has-text('subscribers')";
            page.waitForSelector(subscriberSelector);
            String subsText = page.locator(subscriberSelector).first().textContent();
            System.out.println("Subscribers: " + (subsText != null ? subsText.trim() : notFoundMsg));

            // Number of videos
            String videoSelector = "span:has-text('videos')";
            page.waitForSelector(videoSelector);
            String videosText = page.locator(videoSelector).first().textContent();
            System.out.println("No. of videos: " + (videosText != null ? videosText.trim() : notFoundMsg));
            System.out.println("-----------------------------------------");
            
            System.out.println("[Action]: Click on Playlist button");
            String playlistSelector = "div.yt-tab-shape__tab:has-text('Playlists')";
            page.locator(playlistSelector).click();
            page.waitForTimeout(4000); // wait for playlists to load
            
            // Extract playlist names
            String playlistNameLocator = "h3 a span.yt-core-attributed-string.yt-core-attributed-string--white-space-pre-wrap";
            //Locator playlists = page.locator("span.yt-core-attributed-string.yt-core-attributed-string--white-space-pre-wrap");
            Locator playlists = page.locator(playlistNameLocator);
            int count = playlists.count();
            
            System.out.println("\n-------- Playlists Information -------");
            for (int i = 0; i < count; i++) {
                String playlistName = playlists.nth(i).innerText().trim();
                System.out.println((i + 1) + ". " + playlistName);
            }
            System.out.println("-------------------------------------");
            browser.close();
            System.out.println("Closing Browser now");
        }
    }
    
    public static void displayWebsiteInfo(Page page) {
        System.out.println("\n------------ Website Information ------------");
        System.out.println("Title: " + page.title());
        System.out.println("URL: " + page.url());

        String metaDescription = page.locator("meta[name='description']")
                                     .getAttribute("content");
        if (metaDescription == null || metaDescription.isBlank()) {
            System.out.println("Meta Description: N/A");
        } else {
            System.out.println("Meta Description:");
            printWrappedText(metaDescription, 10); // wrap text at 10 words per line
        }

        int linkCount = page.locator("a").count();
        System.out.println("Total Links on Page: " + linkCount);

        System.out.println("---------------------------------------------");
    }
    // Helper method to wrap text into lines of N words
    private static void printWrappedText(String text, int wordsPerLine) {
        String[] words = text.split("\\s+");
        StringBuilder line = new StringBuilder();
        int count = 0;

        for (String word : words) {
            line.append(word).append(" ");
            count++;
            if (count == wordsPerLine) {
                System.out.println(line.toString().trim());
                line.setLength(0); // reset
                count = 0;
            }
        }
        if (line.length() > 0) {
            System.out.println(line.toString().trim()); // print remaining words
        }
    }
}
