package com.sunmathi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * LibraryTest Class
 *
 * This class contains unit test cases for the Library Management System.
 * It verifies the functionality of adding books and creating book objects.
 *
 * Refactoring Improvements:
 * - Added JavaDoc comments.
 * - Improved code readability.
 * - Added comments for better understanding.
 * - Followed clean coding standards.
 */
public class LibraryTest {

    /**
     * Test case to verify whether a book is successfully
     * added to the library.
     */
    @Test
    public void testAddBook() {

        // Create Library object
        Library library = new Library();

        // Create Book object
        Book book = new Book(1, "Java", "James");

        // Add book to library
        library.addBook(book);

        // Verify the library contains one book
        assertEquals(1, library.getBooks().size());
    }

    /**
     * Test case to verify the Book object stores
     * correct values.
     */
    @Test
    public void testBookCreation() {

        // Create Book object
        Book book = new Book(1, "Java", "James");

        // Verify Book ID
        assertEquals(1, book.getId());

        // Verify Book Title
        assertEquals("Java", book.getTitle());

        // Verify Book Author
        assertEquals("James", book.getAuthor());
    }
}