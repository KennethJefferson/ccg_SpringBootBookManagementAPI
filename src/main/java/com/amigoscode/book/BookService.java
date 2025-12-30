package com.amigoscode.book;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Book Service - Business Logic Layer.
 *
 * The @Service annotation:
 * - Marks this class as a Spring-managed bean
 * - Indicates it contains business logic
 * - Enables dependency injection
 *
 * This layer:
 * - Contains business rules and validation
 * - Coordinates between controllers and repositories
 * - Transforms data between layers if needed
 */
@Service
public class BookService {

    private final BookRepository bookRepository;

    /**
     * Constructor-based dependency injection.
     *
     * Spring automatically injects the BookRepository bean
     * when creating an instance of BookService.
     *
     * Constructor injection is preferred because:
     * - Dependencies are explicit and required
     * - Supports immutability (final fields)
     * - Makes testing easier (can pass mocks)
     *
     * @param bookRepository The repository for data access
     */
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Retrieves all books.
     *
     * This method delegates to the repository layer.
     * In a real application, you might add:
     * - Business validation
     * - Data transformation
     * - Caching logic
     * - Access control checks
     *
     * @return List of all books
     */
    public List<Book> getAllBooks() {
        return bookRepository.selectAllBooks();
    }
}
