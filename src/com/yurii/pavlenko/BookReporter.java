package com.yurii.pavlenko;

/**
 * Service responsible for displaying book information.
 */
public class BookReporter {
    public void printBookDetails(Book book) {
        System.out.println("Book: " + book.bookTitle + ", pages: " + book.numberOfPages);
    }
}