package com.amigoscode.book;

import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Book Repository - Data Access Layer.
 *
 * The @Repository annotation:
 * - Marks this class as a Spring-managed bean
 * - Indicates it's a data access component
 * - Enables exception translation for database errors
 *
 * In a real application, this would:
 * - Extend JpaRepository<Book, Long> for CRUD operations
 * - Interact with the actual database
 *
 * For this exercise, we're using in-memory data to demonstrate
 * the N-tier architecture pattern.
 */
@Repository
public class BookRepository {

    /**
     * Retrieves all books from the data store.
     *
     * In a real application with Spring Data JPA, you would use:
     * - bookRepository.findAll()
     * - Custom query methods
     *
     * @return List of all books
     */
    public List<Book> selectAllBooks() {
        // Returning sample data for demonstration
        // In production, this would query the database
        return List.of(
                new Book("Amigoscode Spring Boot")
        );
    }
}
