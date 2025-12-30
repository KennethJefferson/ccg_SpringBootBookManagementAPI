package com.amigoscode.book;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Book Controller - Presentation/API Layer.
 *
 * The @RestController annotation combines:
 * - @Controller - marks as a web controller
 * - @ResponseBody - automatically serializes return values to JSON
 *
 * The @RequestMapping("api/v1/books") sets the base path for all endpoints.
 * Using versioning (v1) in the API path is a best practice for API evolution.
 *
 * This layer:
 * - Handles HTTP requests
 * - Maps URLs to handler methods
 * - Delegates to the service layer
 * - Returns HTTP responses
 */
@RestController
@RequestMapping("api/v1/books")
public class BookController {

    private final BookService bookService;

    /**
     * Constructor-based dependency injection.
     *
     * Spring automatically injects the BookService bean
     * when creating an instance of BookController.
     *
     * @param bookService The service for business logic
     */
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * GET /api/v1/books - Retrieves all books.
     *
     * The @GetMapping annotation:
     * - Maps HTTP GET requests to this method
     * - Can specify a path (empty = use class-level @RequestMapping)
     *
     * Spring automatically:
     * - Serializes the List<Book> to JSON
     * - Sets Content-Type: application/json
     * - Returns HTTP 200 OK status
     *
     * @return List of all books in JSON format
     */
    @GetMapping
    public List<Book> getBooks() {
        return bookService.getAllBooks();
    }
}
