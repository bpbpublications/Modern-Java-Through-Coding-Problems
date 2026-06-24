/**
 * Chapter 9: Web Scrapping & API Integration
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Advanced Website Analyzer
 */
package com.learning.java.chapter9.WebScraping;

import com.learning.java.chapter9.WebScraping.AdvancedWebsiteAnalyzer.Report;

public class RunAdvancedWebsiteAnalyzer {

    public static void main(String[] args) {
    	AdvancedWebsiteAnalyzer analyzer = new AdvancedWebsiteAnalyzer();
        
        // Test different website types
        String[] testUrls = {
            "https://www.bankofengland.co.uk/markets/eligible-collateral",
            "https://www.fhlb-of.com/ofweb_userWeb/pageBuilder/debt-securities-21",
            "https://github.com",      
            "https://stackoverflow.com",    
            "https://wikipedia.org",
            "https://www.youtube.com/@FunTime4Kids/videos",
            "https://finance.yahoo.com/",
            "https://www.openfigi.com/"
        };
        
        for (String url : testUrls) {
            try 
            {
            	Report report = analyzer.analyze(url);
                report.printWebsiteAnalysis();
                
            } catch (Exception e) {
                System.err.println("Error analyzing " + url + ": " + e.getMessage());
            }
        }
    }
}
