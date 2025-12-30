# Usage Guide - Book Management API

## Quick Start

### 1. Build the Project

```bash
mvn clean install
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

Or run the `Application.java` main class directly from your IDE.

### 3. Test the API

```bash
curl http://localhost:8080/api/v1/books
```

## API Reference

### Get All Books

**Endpoint:** `GET /api/v1/books`

**Response:**
```json
[
  {
    "name": "Amigoscode Spring Boot"
  }
]
```

**Status Codes:**
- `200 OK` - Success

## Testing from IntelliJ IDEA

As demonstrated in the course, IntelliJ IDEA provides a built-in HTTP client:

1. Open `BookController.java`
2. Click the green HTTP icon next to `@GetMapping`
3. Select "Generate request in HTTP Client"
4. Click the green play button to execute

## Understanding the Request Flow

When you call `GET /api/v1/books`:

```
1. HTTP Request → BookController.getBooks()
                        │
                        ▼
2. Controller calls → BookService.getAllBooks()
                        │
                        ▼
3. Service calls → BookRepository.selectAllBooks()
                        │
                        ▼
4. Repository returns → List<Book>
                        │
                        ▼
5. Data flows back → JSON Response
```

## Dependency Injection in Action

When the application starts, Spring:

1. Scans for components (`@RestController`, `@Service`, `@Repository`)
2. Creates instances of each component
3. Injects dependencies via constructors

```java
// Spring creates BookRepository first
BookRepository repository = new BookRepository();

// Then creates BookService, injecting the repository
BookService service = new BookService(repository);

// Finally creates BookController, injecting the service
BookController controller = new BookController(service);
```

## Extending the API

### Adding a New Endpoint

To add a `GET /api/v1/books/{id}` endpoint:

**1. Update Repository:**
```java
public Book selectBookById(Long id) {
    // Find book by ID
    return new Book("Sample Book");
}
```

**2. Update Service:**
```java
public Book getBookById(Long id) {
    return bookRepository.selectBookById(id);
}
```

**3. Update Controller:**
```java
@GetMapping("{id}")
public Book getBook(@PathVariable Long id) {
    return bookService.getBookById(id);
}
```

### Adding POST, PUT, DELETE

```java
// In BookController

@PostMapping
public Book createBook(@RequestBody Book book) {
    return bookService.createBook(book);
}

@PutMapping("{id}")
public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
    return bookService.updateBook(id, book);
}

@DeleteMapping("{id}")
public void deleteBook(@PathVariable Long id) {
    bookService.deleteBook(id);
}
```

## Common Issues

### Port Already in Use

If you see "Port 8080 is already in use":

**Option 1:** Stop the other application using port 8080

**Option 2:** Change the port in `application.properties`:
```properties
server.port=8081
```

### Bean Not Found

If you see "No qualifying bean of type... found":

1. Ensure all classes have correct annotations (`@RestController`, `@Service`, `@Repository`)
2. Ensure classes are in a subpackage of the main application class
3. Check for typos in class names

## H2 Database Console

Access the H2 console at: `http://localhost:8080/h2-console`

Connection details:
- JDBC URL: `jdbc:h2:mem:bookdb`
- Username: `sa`
- Password: (leave empty)

## Development Tips

1. **Hot Reload**: With `spring-boot-devtools`, changes trigger automatic restart
2. **Debug Logging**: Set `logging.level.com.amigoscode=DEBUG` for detailed logs
3. **IDE Support**: Use IntelliJ's HTTP client for quick API testing
