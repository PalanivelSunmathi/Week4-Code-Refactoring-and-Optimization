package com.sunmathi;

/**
 * Book Class
 *
 * This class represents a single book in the Library Management System.
 * It stores the book's ID, title, and author information.
 *
 * Refactoring Improvements:
 * - Added proper documentation comments.
 * - Improved code readability.
 * - Maintained encapsulation using private variables.
 * - Used getter methods for controlled access.
 */

public class Book {

    // Unique ID of the book
    private int id;

    // Title of the book
    private String title;

    // Author name of the book
    private String author;

    /**
     * Constructor to initialize book details.
     *
     * @param id Book ID
     * @param title Book title
     * @param author Book author
     */
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    /**
     * Returns the book ID.
     *
     * @return Book ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the book title.
     *
     * @return Book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the author name.
     *
     * @return Author name
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Returns the formatted book details.
     *
     * @return Book information
     */
    @Override
    public String toString() {
        return "Book ID: " + id +
               ", Title: " + title +
               ", Author: " + author;
    }
}