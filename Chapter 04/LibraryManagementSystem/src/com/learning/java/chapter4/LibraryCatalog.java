/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Map
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Library Catalog
 */
package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Map
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Library Catalog
 */
public class LibraryCatalog 
{
	 // Primary map keyed by BookId
    private final Map<BookId, Book> catalog = new HashMap<>();

    // Multimap‑style index: genre → list of books
    private final Map<String, List<Book>> booksByGenre = new HashMap<>();
    
    // Map -> put operation 
    public void addBook(BookId id, Book book) {
        catalog.put(id, book);
        
        // Maintain genre index (multimap)
        booksByGenre
            .computeIfAbsent(book.genre(), k -> new ArrayList<>())
            .add(book);
    }
    // Map -> remove operation
    public void removeBook(BookId id) {
        Book removed = catalog.remove(id);
        
        if (removed != null) {
            List<Book> list = booksByGenre.get(removed.genre());
            if (list != null) {
                list.remove(removed);
                if (list.isEmpty()) booksByGenre.remove(removed.genre());
            }
        }
    }
    // Map -> containsKey operation
    public boolean hasBook(BookId id) {
        return catalog.containsKey(id);
    }
    // Map -> Iterating over value v
    public void printAllBooks() {
    	catalog.forEach((k, v) -> System.out.println(k + " => " + v));
    }

    // Multimap query
    public List<Book> getBooksByGenre(String genre) {
        return booksByGenre.getOrDefault(genre, List.of());
    }
    
    public Map<BookId, Book> getBookData() {
        return catalog;
    }
    

}
