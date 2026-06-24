/**
 * Chapter 9: Web Scrapping & API Integration - Website Analyzer
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Website Analyzer
 */
package com.learning.java.chapter9.WebScraping;

public class RunWebsiteAnalyzer {

    public static void main(String[] args) {
        WebsiteAnalyzer analyzer = new WebsiteAnalyzer();
        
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
                WebsiteAnalyzer.WebsiteInfo info = analyzer.analyzeWebsite(url);
                info.printWebsiteAnalysis();
                System.out.println("\n" + "=".repeat(50) + "\n");
                
            } catch (Exception e) {
                System.err.println("Error analyzing " + url + ": " + e.getMessage());
            }
        }
    }
}
