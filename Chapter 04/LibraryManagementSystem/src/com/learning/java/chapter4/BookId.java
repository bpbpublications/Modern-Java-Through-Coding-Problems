/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Map
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * BookId
 */
package com.learning.java.chapter4;

import java.util.Objects;

public class BookId implements Comparable<BookId> {
    private final String isbn;
    private final int edition;

    public BookId(String isbn, int edition) {
        this.isbn = isbn;
        this.edition = edition;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BookId other)) return false;
        return edition == other.edition && Objects.equals(isbn, other.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, edition);
    }

    @Override
    public String toString() {
        return isbn + " (Edition " + edition + ")";
    }

    @Override
    public int compareTo(BookId other) {
        int isbnCompare = this.isbn.compareTo(other.isbn);
        return (isbnCompare != 0) ? isbnCompare : Integer.compare(this.edition, other.edition);
    }
}
