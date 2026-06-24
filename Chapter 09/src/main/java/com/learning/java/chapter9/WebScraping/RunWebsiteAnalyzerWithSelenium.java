/**
 * Chapter 9: Web Scrapping & API Integration
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Website Analyzer with Selenium
 */
package com.learning.java.chapter9.WebScraping;

public class RunWebsiteAnalyzerWithSelenium {

    public static void main(String[] args) {
    	WebsiteAnalyzerWithSelenium analyzer = new WebsiteAnalyzerWithSelenium();
        
        // Test different website types
        String[] testUrls = {
            "https://www.bankofengland.co.uk/markets/eligible-collateral",
            "https://www.fhlb-of.com/ofweb_userWeb/pageBuilder/debt-securities-21",
            "https://github.com",      
            "https://stackoverflow.com",    
            "https://wikipedia.org",
            "https://www.youtube.com/@FunTime4Kids/videos",
            "https://finance.yahoo.com/"
        };
        
        for (String url : testUrls) {
            try {
            	WebsiteAnalyzerWithSelenium.WebsiteInfo info = analyzer.analyzeWebsite(url);
            	info.printAnalysis();
                
            } catch (Exception e) {
                System.err.println("Error analyzing " + url + ": " + e.getMessage());
            }
            finally {
                analyzer.close();
            }
        }
    }
}
