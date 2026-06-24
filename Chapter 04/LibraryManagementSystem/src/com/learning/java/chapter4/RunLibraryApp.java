/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Map
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Library App
 */
package com.learning.java.chapter4;

public class RunLibraryApp {
    public static void main(String[] args) {
        LibraryCatalog catalog = new LibraryCatalog();

        catalog.addBook(new BookId("978-0134685991", 4), new Book("Effective Java", "Joshua Bloch", "Programming"));
        catalog.addBook(new BookId("978-0596009205", 12), new Book("Head First Java", "Kathy Sierra", "Education"));
        catalog.addBook(new BookId("978-0321356680", 4), new Book("Thinking in Java", "	Bruce Eckel", "Programming"));
        catalog.addBook(new BookId("978-8131728155", 2), new Book("Head First Design Patterns", "Kathy Sierra", "Education"));

        System.out.println("Full catalog:");
        catalog.printAllBooks();
        
        System.out.println("\nProgramming books only (multimap view):");
        catalog.getBooksByGenre("Programming").forEach(System.out::println);
    }
}
