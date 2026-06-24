/**
 * Chapter 9: Web Scrapping & API IntegrationL
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Website Analyzer With the help of Selenium
 */

package com.learning.java.chapter9.WebScraping;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebsiteAnalyzerWithSelenium {

    private final WebDriver driver;

    public WebsiteAnalyzerWithSelenium() {
        // Set up ChromeDriver in headless mode
        String chromeDriverPath = "C://drivers//chromedriver//chromedriver-win64//chromedriver.exe";
    	System.setProperty("webdriver.chrome.driver", chromeDriverPath);
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");  // Use new headless mode
        options.addArguments("--disable-gpu");   // optional for Linux/Windows
        options.addArguments("--window-size=1920,1080"); // ensure full page
        this.driver = new ChromeDriver(options);
    }

    public WebsiteInfo analyzeWebsite(String url) {
        try {
            driver.get(url);

            // Wait for page load, simple approach (better with WebDriverWait)
            Thread.sleep(5000);

            String pageSource = driver.getPageSource();

            // Simplified Dynamic Detection
            boolean hasDynamicElements = false;

            // React indicators
            if (!driver.findElements(By.xpath("//*[ @data-reactroot or @id='root' or contains(@class,'react') ]")).isEmpty())
            	hasDynamicElements = true;
            // Angular indicators
            if (!driver.findElements(By.xpath("//*[ @ng-app or contains(@class,'ng-') or starts-with(@ng-version,'') ]")).isEmpty())
            	hasDynamicElements = true;
            // Vue indicators
            if (!driver.findElements(By.xpath("//*[ contains(@class,'vue') or @id='app' ]")).isEmpty())
            	hasDynamicElements = true;           

            // Also check if loaded HTML contains AJAX-related keywords (simplified)
            if (pageSource.contains("XMLHttpRequest") || pageSource.contains("fetch(") || pageSource.contains("axios")) {
                hasDynamicElements = true;
            }

            String type = hasDynamicElements ? "Dynamic (Selenium detected)" : "Static (Selenium detected)";

            return new WebsiteInfo(url, driver.getTitle(), pageSource.length(), type);

        } catch (Exception e) {
            throw new RuntimeException("Failed to analyze website with Selenium: " + url, e);
        } finally {
            // You can keep driver open or close it here based on your flow
            // driver.quit();
        }
    }

    public void close() {
        if (driver != null) driver.quit();
    }


    // Simplified WebsiteInfo class for demo
    public static class WebsiteInfo {
        private final String url;
        private final String title;
        private final int contentLength;
        private final String detectionType;

        public WebsiteInfo(String url, String title, int contentLength, String detectionType) {
            this.url = url;
            this.title = title;
            this.contentLength = contentLength;
            this.detectionType = detectionType;
        }

        public void printAnalysis() {
            System.out.println("Website Analysis Report:");
            System.out.printf("URL: %s%n", url);
            System.out.printf("Title: %s%n", title);
            System.out.printf("Content Length: %d characters%n", contentLength);
            System.out.printf("Type: %s%n", detectionType);
        }
    }

    // Demo Main method
    public static void main(String[] args) {
    	WebsiteAnalyzerWithSelenium analyzer = new WebsiteAnalyzerWithSelenium();
        try {
            WebsiteInfo info = analyzer.analyzeWebsite("https://finance.yahoo.com/");
            info.printAnalysis();
        } finally {
            analyzer.close();
        }
    }
}
