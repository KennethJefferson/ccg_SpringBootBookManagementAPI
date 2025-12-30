# Spring Boot Book Management API

A REST API for managing books, demonstrating the N-tier architecture pattern with Spring Boot. This project follows the same structure as the Person API exercise, implementing Controller, Service, and Repository layers with dependency injection.

## Project Overview

This is a beginner-level exercise from the Amigoscode Spring Boot Master Class. It reinforces the N-tier architecture pattern by having students create a secondary domain (Book) following the same patterns learned with the Person domain.

## Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    Client (Browser/Postman)             │
└─────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────┐
│              BookController (@RestController)            │
│                   /api/v1/books                          │
│  - Handles HTTP requests                                │
│  - Maps endpoints to service methods                    │
└─────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────┐
│                  BookService (@Service)                  │
│  - Business logic layer                                 │
│  - Coordinates between controller and repository        │
└─────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────┐
│              BookRepository (@Repository)                │
│  - Data access layer                                    │
│  - Interacts with database                              │
└─────────────────────────────────────────────────────────┘
```

## Tech Stack

- **Java 17+**
- **Spring Boot 3.x**
- **Spring MVC** - REST API endpoints
- **Spring Data JPA** - Data access (prepared for future database integration)
- **Maven** - Build tool

## Project Structure

```
src/
└── main/
    └── java/
        └── com/
            └── amigoscode/
                ├── Application.java          # Main application class
                └── book/
                    ├── Book.java             # Domain record
                    ├── BookController.java   # REST controller
                    ├── BookService.java      # Business logic
                    └── BookRepository.java   # Data access
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Running the Application

1. Navigate to the project directory:
   ```bash
   cd Project_SpringBootBookManagementAPI
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

4. The API will be available at `http://localhost:8080`

## API Endpoints

### Get All Books

```http
GET /api/v1/books
```

**Response:**
```json
[
  {
    "name": "Amigoscode Spring Boot"
  }
]
```

## Dependency Injection Flow

The application uses constructor-based dependency injection:

1. **BookController** depends on **BookService**
2. **BookService** depends on **BookRepository**
3. Spring automatically wires these dependencies at runtime

```java
// BookController
@RestController
@RequestMapping("api/v1/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;  // Injected by Spring
    }
}
```

## Key Concepts Demonstrated

### 1. N-Tier Architecture
- **Presentation Layer**: `BookController` - handles HTTP requests/responses
- **Business Layer**: `BookService` - contains business logic
- **Data Access Layer**: `BookRepository` - database operations

### 2. Spring Annotations
- `@RestController` - Combines `@Controller` and `@ResponseBody`
- `@RequestMapping` - Maps web requests to handler methods
- `@Service` - Marks a class as a service component
- `@Repository` - Marks a class as a data repository
- `@GetMapping` - Maps HTTP GET requests

### 3. Java Records
- `Book` is implemented as a Java record for immutable data modeling
- Records automatically generate constructor, getters, equals, hashCode, and toString

### 4. Dependency Injection
- Constructor injection for required dependencies
- Spring IoC container manages object creation and wiring

## Exercise Objectives

This exercise reinforces:
- Creating domain packages following established patterns
- Implementing the N-tier architecture independently
- Using Spring annotations correctly
- Understanding dependency injection flow
- Building REST APIs with Spring MVC

## Testing the API

Using cURL:
```bash
curl http://localhost:8080/api/v1/books
```

Using IntelliJ HTTP Client (as shown in the course):
- Click the HTTP icon in the controller's `@GetMapping` annotation
- Click "Generate Request" to create a `.http` file
- Execute the request directly from the IDE

## Next Steps

After completing this exercise, you can extend the API by adding:
- Additional endpoints (POST, PUT, DELETE)
- Database integration with Spring Data JPA
- Validation with Bean Validation
- Error handling with `@ExceptionHandler`
- Unit and integration tests

## Course Reference

This project is from:
- **Course**: Spring Boot Master Class by Amigoscode
- **Sections**: 8 - Exercise, 9 - Exercise Solution
- **Topic**: N-Tier Architecture and Dependency Injection

## License

This project is for educational purposes as part of the Amigoscode Spring Boot Master Class.
