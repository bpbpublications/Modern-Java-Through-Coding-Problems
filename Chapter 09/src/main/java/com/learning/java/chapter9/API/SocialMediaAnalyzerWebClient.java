/**
 * Chapter 9: Web Scrapping & API Integration - Social Media
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Social Media Post Analyzer using Web Client
 */
package com.learning.java.chapter9.API;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

public class SocialMediaAnalyzerWebClient {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private static final WebClient webClient = WebClient.create(BASE_URL);

    public static void main(String[] args) {

        // 1. Get all posts
        List<Post> posts = webClient.get()
                .uri("/posts")
                .retrieve()
                .bodyToFlux(Post.class)
                .collectList()
                .block();

        System.out.println("Total Posts: " + (posts != null ? posts.size() : 0));

        // 2. Create a new post (safe operation)
        Post newPost = new Post();
        newPost.setUserId(1);
        newPost.setTitle("My New Post");
        newPost.setBody("This is a new post created via WebClient.");

        Post createdPost = webClient.post()
                .uri("/posts")
                .body(Mono.just(newPost), Post.class)
                .retrieve()
                .bodyToMono(Post.class)
                .block();

        System.out.println("\nCreated Post: " + createdPost);
        
        // Add created post to local list for accurate analysis
        if (posts != null && createdPost != null) {
            posts.add(createdPost);
        }

        // 3. Retrieve popular albums (top 5 albums)
        List<Album> albums = webClient.get()
                .uri("/albums")
                .retrieve()
                .bodyToFlux(Album.class)
                .collectList()
                .block();

        System.out.println("\nTop 5 Albums:");
        if (albums != null) {
            albums.stream().limit(5).forEach(System.out::println);
        }

        // 4. Optional: Analyze posts by user
        if (posts != null) {
            System.out.println("\nTop 4 Posts Count by User:");
            posts.stream()
                    .collect(Collectors.groupingBy(Post::getUserId, Collectors.counting()))
                    .entrySet()
                    .stream()
                    .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue())) // Descending
                    .limit(4)
                    .forEach(entry -> System.out.println("User " + entry.getKey() + " -> " + entry.getValue() + " posts"));
        }
    }
}


