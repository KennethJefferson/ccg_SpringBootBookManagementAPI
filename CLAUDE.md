# CLAUDE.md - AI Assistant Guide

## Project Overview

This is a beginner-level Spring Boot project demonstrating N-tier architecture with dependency injection. It was created as an exercise from the Amigoscode Spring Boot Master Class.

## Key Architecture

```
BookController (@RestController)
        │
        ▼
BookService (@Service)
        │
        ▼
BookRepository (@Repository)
```

## Important Files

| File | Purpose |
|------|---------|
| `Application.java` | Main entry point |
| `book/Book.java` | Domain record (immutable data) |
| `book/BookController.java` | REST API endpoints |
| `book/BookService.java` | Business logic |
| `book/BookRepository.java` | Data access |

## Build & Run Commands

```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Test endpoint
curl http://localhost:8080/api/v1/books
```

## API Endpoint

- `GET /api/v1/books` - Returns list of books

## Key Patterns Used

1. **Constructor Injection**: All dependencies are injected via constructors
2. **Java Records**: `Book` is an immutable record
3. **Layer Separation**: Clear separation between presentation, business, and data layers
4. **REST Conventions**: Standard REST endpoint naming (`/api/v1/books`)

## When Extending This Project

### Adding New Endpoints

1. Add method to `BookRepository` first
2. Add corresponding method to `BookService`
3. Add endpoint method to `BookController`

### Adding New Entities

Follow the same package structure:
```
src/main/java/com/amigoscode/
├── book/
│   ├── Book.java
│   ├── BookController.java
│   ├── BookService.java
│   └── BookRepository.java
└── newentity/
    ├── NewEntity.java
    ├── NewEntityController.java
    ├── NewEntityService.java
    └── NewEntityRepository.java
```

## Common Tasks

### Change the port
Edit `src/main/resources/application.properties`:
```properties
server.port=8081
```

### Add database persistence
1. Convert `Book` record to JPA entity class
2. Change `BookRepository` to extend `JpaRepository<Book, Long>`
3. Update `application.properties` with database configuration

## Testing Guidelines

- Test each layer independently
- Mock dependencies when testing individual layers
- Use `@WebMvcTest` for controller tests
- Use `@DataJpaTest` for repository tests
- Use `@SpringBootTest` for integration tests

## Course Context

This project follows the Person API pattern taught earlier in the course. Students implement the same architecture for a different domain (Book vs Person) to reinforce learning.
