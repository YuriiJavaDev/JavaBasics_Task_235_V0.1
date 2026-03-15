package com.yurii.pavlenko;

/**
 * Main application for the Digital Library system.
 */
public class LibraryApp {

    public static void main(String[] args) {
        LibraryService librarian = new LibraryService();
        BookReporter reporter = new BookReporter();

        // Registering a book without data
        Book placeholderBook = librarian.createUnknownBook();

        // Registering a defined book
        Book javaBook = librarian.createDefinedBook("Java for Teapots", 350);

        System.out.println("[LIBRARY]: New arrivals registered:");

        // Presenting both books
        reporter.printBookDetails(placeholderBook);
        reporter.printBookDetails(javaBook);
    }
}