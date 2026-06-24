/**
 * Chapter 9: Web Scrapping & API Integration - AI
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Sentiment Analyzer using Open AI 
 */
package com.learning.java.chapter9.AIML;

import java.util.List;

public class RunSentimentAnalysis {

    public static void main(String[] args) {
        // Example scraped reviews/news
        List<String> scrapedTexts = List.of(
                "This product exceeded my expectations, very happy with the quality!",
                "The service was terrible and the staff were unhelpful.",
                "It’s okay, nothing exceptional but not bad either."
        );

        SentimentAnalyzer analyzer = new SentimentAnalyzer();

        System.out.println("******** Sentiment Analysis Report ********");
        for (String text : scrapedTexts) {
            String sentiment = analyzer.analyzeSentiment(text);
            System.out.println("Review: " + text);
            //System.out.println("Sentiment: " + sentiment);
            System.out.println("Sentiment: ");
            printInMultipleLines(sentiment, 10);
            System.out.println("----------------------------------------------");
        }
    }
    
    public static void printInMultipleLines(String text, int wordsPerLine) {
        if (text == null || text.isEmpty() || wordsPerLine <= 0) {
            System.out.println(text); // fallback
            return;
        }

        String[] words = text.split("\\s+"); // split by whitespace
        int count = 0;

        for (String word : words) {
            System.out.print(word + " ");
            count++;

            if (count >= wordsPerLine) {
                System.out.println(); // move to next line
                count = 0;
            }
        }

        if (count != 0) { // print remaining words
            System.out.println();
        }
    }
}
