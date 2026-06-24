/**
 * Chapter 9: Web Scrapping & API Integration - Social Media
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Social Media Post Analyzer
 */
package com.learning.java.chapter9.API;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.client.RestTemplate;

public class SocialMediaPostAnalyzer {

    private static final String POSTS_API = "https://jsonplaceholder.typicode.com/posts";

    public static void main(String[] args) 
    {
        RestTemplate restTemplate = new RestTemplate();

        // Fetch all posts
        Post[] posts = restTemplate.getForObject(POSTS_API, Post[].class);
        if (posts == null) {
            System.out.println("No posts found!");
            return;
        }

        List<Post> postList = Arrays.asList(posts);

        // 1. Count posts by user
        Map<Integer, Long> postsByUser = postList.stream()
                .collect(Collectors.groupingBy(Post::getUserId, Collectors.counting()));
        System.out.println("Posts Count by User: " + postsByUser);

        // 2. Search for keyword "qui" in title or body
        String keyword = "qui";
        List<Post> keywordMatches = postList.stream()
                .filter(p -> p.getTitle().contains(keyword) || p.getBody().contains(keyword))
                .collect(Collectors.toList());
        System.out.println("\nPosts containing keyword '" + keyword + "': " + keywordMatches.size());
        keywordMatches.stream().limit(3).forEach(System.out::println);

        // 3. Top 3 users by post count
        System.out.println("\nTop 3 Active Users:");
        postsByUser.entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(3)
                .forEach(entry -> System.out.println("User " + entry.getKey() + " -> " + entry.getValue() + " posts"));
    }
}

