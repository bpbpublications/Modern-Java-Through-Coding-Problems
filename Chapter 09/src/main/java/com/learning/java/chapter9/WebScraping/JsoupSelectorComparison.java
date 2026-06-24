/**
 * Chapter 9: Web Scrapping & API Integration - Compare Methods
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Will scrape FHLB website, which is Federal Home Loan Bank system, 
 * a group of 11 regional, government-sponsored banks.
 * Goal is to find the url of New Bond Issuance by looking for particular text
 * This will explore two methods CSS and Text based
 */
package com.learning.java.chapter9.WebScraping;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class JsoupSelectorComparison {
	private static String url = "https://www.fhlb-of.com/ofweb_userWeb/pageBuilder/debt-securities-21";
    public static void main(String[] args) throws Exception {
        String textToSearch = "New Bond Issues";

        // 1️⃣ Fetch the HTML page (static content only)
        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0")
                .get();

        System.out.println("---- CSS Selector Method----");
        Elements links = doc.select("a:has(span:matchesOwn(^" + textToSearch + "$))");
        if (!links.isEmpty()) {
            Element link = links.first();
            String href = link.attr("href");
            // Clean URL (remove jsessionid)
            String cleanHref = href.split(";")[0];
            String fullUrl = "https://www.fhlb-of.com" + cleanHref;
            System.out.println("Full URL: " + fullUrl);
        } else {
            System.out.println(textToSearch + " link not found!");
        }

        System.out.println("\n---- Text Matching ----");
        // Filter elements by text content
        Elements allElements = doc.getAllElements();
        for (Element e : allElements) {
            if (e.text().equalsIgnoreCase(textToSearch)) {
                // Find the closest <a> ancestor
                Element link = e.tagName().equals("a") ? e : e.closest("a");
                if (link != null) {
                    String href = link.attr("href");
                    // Remove jsessionid for clean URL
                    String cleanHref = href.split(";")[0];
                    String fullUrl = "https://www.fhlb-of.com" + cleanHref;
                    System.out.println("Full URL: " + fullUrl);                    
                }
                break; // Stop after the first match
            }
        }
    }
}
