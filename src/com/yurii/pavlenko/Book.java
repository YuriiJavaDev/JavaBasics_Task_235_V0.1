package com.yurii.pavlenko;

/**
 * Data model for a Book with flexible initialization.
 */
public class Book {
    public String bookTitle;
    public int numberOfPages;

    /**
     * No-argument constructor.
     * Sets default values for unknown books.
     */
    public Book() {
        this.bookTitle = "Untitled";
        this.numberOfPages = 0;
    }

    /**
     * Parameterized constructor.
     * Sets specific title and page count.
     */
    public Book(String title, int pages) {
        this.bookTitle = title;
        this.numberOfPages = pages;
    }
}