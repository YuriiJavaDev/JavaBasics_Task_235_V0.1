package com.yurii.pavlenko;

/**
 * Service that manages book registration logic.
 */
public class LibraryService {

    /**
     * Creates a book without data (uses default constructor).
     */
    public Book createUnknownBook() {
        return new Book();
    }

    /**
     * Creates a book with specific data (uses parameterized constructor).
     */
    public Book createDefinedBook(String title, int pages) {
        return new Book(title, pages);
    }
}