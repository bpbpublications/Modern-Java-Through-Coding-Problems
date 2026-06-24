/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Map
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Book PoJo class
 */
package com.learning.java.chapter4;

public class Book {
    private final String title;
    private final String author;
    private final String genre;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    public String genre() { return genre; }
    
    @Override
    public String toString() {
        return title + " by " + author + " [" + genre + "]";
    }
}
