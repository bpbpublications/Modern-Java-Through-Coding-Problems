/**
 * Chapter 9: Web Scrapping & API Integration - Website Analyzer
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: 
 * Website Analyzer using HttpClient 
 */
package com.learning.java.chapter9.WebScraping;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class WebsiteAnalyzer {
    
    private final HttpClient client;
    
    public WebsiteAnalyzer() {
        this.client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .build();
    }
    
    public WebsiteInfo analyzeWebsite(String url) {
        return analyzeWithRetry(url, 3);
    }

    public WebsiteInfo analyzeWithRetry(String url, int maxRetries) {
        Exception lastException = null;
        final int baseDelayMillis = 2000;  // Configurable base delay in milliseconds for retry backoff
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofMinutes(2))  // Longer timeout
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                    .header("Accept-Language", "en-US,en;q=0.9")
                    .header("Accept-Encoding", "gzip, deflate, br")
                    .GET()
                    .build();
                
                System.out.println("Analyzing attempt " + attempt + ": " + url);
                long start = System.nanoTime();
                
                HttpResponse<String> response = client.send(request, 
                    HttpResponse.BodyHandlers.ofString());
                
                long durationMs = (System.nanoTime() - start) / 1_000_000;
                
                return new WebsiteInfo(url, response, durationMs, this, false);
                
            } catch (Exception e) {
                lastException = e;
                System.err.println("❌ Attempt " + attempt + " failed: " + e.getMessage());
                
                
                // If not last attempt, wait before retrying with progressive delay
                if (attempt < maxRetries) {
                	int delay = baseDelayMillis * attempt;
                	System.out.println("⏳ Waiting " + delay + "ms before next attempt...");
                    try {
                    	 Thread.sleep(delay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Interrupted during retry", ie);
                    }
                }
            }
        }
        // Throw exception after all retry attempts fail
        throw new RuntimeException("All analysis attempts failed for: " + url, lastException);
    }

    
    
    protected void checkRobotsTxt(String url)
    {
        System.out.println("\n ROBOTS.TXT CONTENT (first 200 chars):");
    	try 
        {
            String robotsUrl = url.endsWith("/") ? url + "robots.txt" : url + "/robots.txt";
            HttpRequest robotsReq = HttpRequest.newBuilder()
                .uri(URI.create(robotsUrl))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
            
            HttpResponse<String> robotsRes = client.send(robotsReq, HttpResponse.BodyHandlers.ofString());
            if (robotsRes.statusCode() == 200) 
            {
                String content = robotsRes.body();
                System.out.println(content.length() > 200 ? content.substring(0, 200) + "..." : content);
            }
            else {
                System.err.println("  Warning: robots.txt not found at ");
                System.err.println("  URL: " + robotsUrl);
                System.err.println("  HTTP status: " + robotsRes.statusCode());
            }
        } catch (Exception e) {
            System.err.println("Error fetching robots.txt from " + url + ": " + e.getMessage());
            e.printStackTrace();
        }

    }
    
    public static class WebsiteInfo {
        private final String url;
        private final HttpResponse<String> response;
        private final String htmlContent;
        private final HttpHeaders headers;
        private final long responseTimeMs;
        private final WebsiteAnalyzer analyzer;
        private boolean hasLightJQuery;
        
        public WebsiteInfo(String url, HttpResponse<String> response, long responseTimeMs, WebsiteAnalyzer analyzer,  boolean hasLightJQuery) {
            this.url = url;
            this.response = response;
            this.htmlContent = response.body();
            this.headers = response.headers();
            this.responseTimeMs = responseTimeMs;
            this.analyzer = analyzer;
            this.hasLightJQuery = hasLightJQuery;
        }
        
        // Detect if website is static or dynamic
        public boolean isStatic() {
            return !isDynamic();
        }
        
        public boolean isDynamic() {
            return hasDynamicUrlPattern() || 
                   hasDynamicHeaders() || 
                   hasJavaScriptFrameworks() || 
                   hasAjaxIndicators();
        }
        
        private boolean hasDynamicUrlPattern() {
            String lowerUrl = url.toLowerCase();
            return lowerUrl.contains(".php") || 
                   lowerUrl.contains(".asp") || 
                   lowerUrl.contains(".jsp") || 
                   lowerUrl.contains(".do") ||
                   lowerUrl.contains("?") ||
                   lowerUrl.contains("=");
        }
        
        private boolean hasDynamicHeaders() {
            Map<String, List<String>> headerMap = headers.map();
            
            // Check Server header
            List<String> serverHeaders = headerMap.get("server");
            if (serverHeaders != null) {
                String server = String.join(" ", serverHeaders).toLowerCase();
                if (server.contains("php") || server.contains("asp") || 
                    server.contains("tomcat") || server.contains("jetty")) {
                    return true;
                }
            }
            
            // Check X-Powered-By header
            List<String> poweredBy = headerMap.get("x-powered-by");
            if (poweredBy != null) {
                String powered = String.join(" ", poweredBy).toLowerCase();
                if (powered.contains("php") || powered.contains("asp") || 
                    powered.contains("express") || powered.contains("spring")) {
                    return true;
                }
            }
            
            // Check Content-Type
            List<String> contentType = headerMap.get("content-type");
            if (contentType != null) {
                String content = String.join(" ", contentType).toLowerCase();
                if (content.contains("application/json") || 
                    content.contains("application/javascript")) {
                    return true;
                }
            }
            
            return false;
        }
        
        private boolean hasJavaScriptFrameworks() {
            String content = htmlContent.toLowerCase();

            boolean hasModernFramework = 
                    content.contains("react")   || content.contains("_react") || content.contains("react-dom") ||
                    content.contains("angular") || content.contains("ng-app") || content.contains("@angular") ||
                    content.contains("vue.js")  || content.contains("vue-")   || content.contains("v-if") || content.contains("v-for") ||
                    content.contains("next.js") || content.contains("nextjs") ||
                    content.contains("nuxt")    || content.contains("gatsby") || 
                    content.contains("svelte")  || content.contains("remix")  ||
                    content.contains("alpinejs") || content.contains("htmx");
            
            // Heavy jQuery usage indicates dynamic behavior
            boolean hasHeavyJQuery = content.contains("jquery") && 
                countOccurrences(content, "ajax") > 3;
                
            // Detect lightweight jQuery / inline scripts
             hasLightJQuery = content.contains("jquery") && 
                (content.contains("$(document).ready") || content.contains("$(") && content.contains(".click"));
                                      
           return hasModernFramework || hasHeavyJQuery || hasLightJQuery;    
            
        }
        
        private boolean hasAjaxIndicators() {
            String content = htmlContent.toLowerCase();
            
            return content.contains("xmlhttprequest") ||
                   content.contains("fetch(") ||
                   content.contains("$.ajax") ||
                   content.contains("axios") ||
                   countOccurrences(content, "api/") > 2;
        }
        
        // Get detected technologies
        public List<String> getDetectedTechnologies() {
            List<String> technologies = new ArrayList<>();
            
            headers.firstValue("server").ifPresent(server -> 
                technologies.add("Server: " + server));
            
            headers.firstValue("x-powered-by").ifPresent(powered -> 
                technologies.add("Powered by: " + powered));
            
            String content = htmlContent.toLowerCase();
            if (content.contains("react")) technologies.add("React");
            if (content.contains("angular")) technologies.add("Angular");
            if (content.contains("vue")) technologies.add("Vue.js");
            if (content.contains("next")) technologies.add("Next.js");
            if (content.contains("nuxt")) technologies.add("Nuxt.js");
            if (content.contains("svelte")) technologies.add("Svelte");
            if (content.contains("alpine")) technologies.add("Alpine.js");
            if (content.contains("jquery")) technologies.add("jQuery");
            if (content.contains("bootstrap")) technologies.add("Bootstrap");
            
            return technologies;
        }
        
        public boolean isFastLoading() {
            return responseTimeMs < 500 && htmlContent.length() < 50000 && !hasJavaScriptFrameworks();
        }
        
        public int getComplexityScore() {
            int score = 0;
            if (hasDynamicUrlPattern()) score += 2;
            if (hasDynamicHeaders()) score += 2;
            if (hasJavaScriptFrameworks()) score += 3;
            if (hasAjaxIndicators()) score += 2;
            if (htmlContent.length() > 100000) score += 1;
            return Math.min(score, 10);
        }
        
        private int countOccurrences(String text, String pattern) {
            return text.split(Pattern.quote(pattern), -1).length - 1;
        }
        
        public void printWebsiteAnalysis() {
            System.out.println("=========== WEBSITE ANALYSIS REPORT ===========");
            System.out.println(" URL: " + url);
            System.out.printf(" Type: %s (Complexity: %d/10)%n", 
                isStatic() ? "Static" : "Dynamic", getComplexityScore());
            System.out.printf(" Performance: %dms response, %s loading%n", 
                responseTimeMs, isFastLoading() ? "Fast" : "Slow");
            System.out.println(" Status: " + response.statusCode());
            System.out.println("\n RECOMMENDED SCRAPING APPROACH:");
            System.out.println("   " + getRecommendedScrapingApproach());
            
            System.out.println("\n DETECTED TECHNOLOGIES:");
            List<String> technologies = getDetectedTechnologies();
            if (technologies.isEmpty()) {
                System.out.println("   - No specific technologies detected");
            } else {
                technologies.forEach(tech -> System.out.println("   - " + tech));
            }


            analyzer.checkRobotsTxt(url);

            
			printSecurityChecks();
            
            System.out.println("\n POTENTIAL CHALLENGES:");
            printScrapingChallenges();
        }
        
        private void printSecurityChecks() {
        	System.out.println("\n SECURITY & COMPLIANCE:"); 
            if (url.startsWith("https")) {
                System.out.println("  ✅ HTTPS enabled");
            } else {
                System.out.println("  ❌ HTTPS not enabled");
            }
            if (headers.firstValue("strict-transport-security").isPresent()) {
                System.out.println("  ✅ HSTS enabled");
            } else {
                System.out.println("  ❌ HSTS not enabled");
            }
            if (headers.firstValue("content-security-policy").isPresent()) {
                System.out.println("  ✅ Content Security Policy (CSP) enabled");
            } else {
                System.out.println("  ❌ CSP not enabled");
            }
        }

        private void printScrapingChallenges() {
            List<String> challenges = new ArrayList<>();
            
            if (getComplexityScore() > 7) {
                challenges.add("High complexity - may have anti-bot protection");
            }
            if (!isFastLoading()) {
                challenges.add("Slow loading - increase timeouts");
            }
            if (hasJavaScriptFrameworks()) {
                challenges.add("JavaScript-heavy - requires browser automation");
            }
            if (!url.startsWith("https")) {
                challenges.add("HTTP only - potential security restrictions");
            }
            
            if (challenges.isEmpty()) {
                System.out.println(" No major challenges detected");
            } else {
                challenges.forEach(challenge -> System.out.println("    " + challenge));
            }
        }

        
        // Add method to recommend scraping approach
        public String getRecommendedScrapingApproach() {
        	
            if (isStatic() && isFastLoading()) {
                return "Use JSoup - Simple HTML parsing sufficient";
            } else if (hasJavaScriptFrameworks()) {
                if (hasLightJQuery) {
                    return "Use JSoup with caution - some light JavaScript behavior may exist";
                } else {
                    return "Use Selenium/Playwright - JavaScript rendering required";
                }
            } else if (hasAjaxIndicators()) {
                return "Use HtmlUnit - AJAX handling needed";
            } else if (getComplexityScore() > 7) {
                return "Use cloud scraping service - High complexity/protection";
            } else {
                return "Try JSoup first, fallback to browser automation";
            }
        }
    }
}
