package com.learning.java.chapter9.WebScraping;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightSelectorComparison {
	private static String pageUrl = "https://www.fhlb-of.com/ofweb_userWeb/pageBuilder/new-bond-issues-48";
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(true)
            );
            Page page = browser.newPage();

            String url = pageUrl;
            page.navigate(url);
            System.out.println("Opening browser: " + url);
            
            String textToSearch =  "Note: Constant = Fixed-Rate"; // text to find

            // Wait for the table or container that holds bond issues
            page.waitForSelector("h2:has-text('Real Time New Bond Issues')");
            
            // 1️⃣ Text selector
            Locator noteText = page.locator("text=" + textToSearch);
            if (noteText.count() > 0) {
                System.out.println("Text Selector: " + noteText.first().innerText());
            }
            
            // 2️⃣ XPath selector
            Locator noteXpath = page.locator("//text()[contains(., '" + textToSearch + "')]");
            if (noteXpath.count() > 0) {
                System.out.println("XPath Selector: " + noteXpath.first().innerText());
            }
            
            // 3️⃣ CSS selector (if you know parent element)
            // Example: Suppose it's inside a div with class 'bond-note'
            Locator noteCss = page.locator("div.bond-note span:has-text('" + textToSearch + "')");
            if (noteCss.count() > 0) {
                System.out.println("CSS Selector: " + noteCss.first().innerText());
            }

            browser.close();
            System.out.println("\nClosing browser");
        }
    }
}
