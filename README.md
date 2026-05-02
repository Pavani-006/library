# Library Management System - Spring Boot Application

## Overview
A Spring Boot application to manage Books and Authors with full CRUD operations (Create, Read, Update).
Built using Spring MVC, Spring Data JPA, JSP views, and H2 in-memory database.

## Entities
- **Author** (One) ↔ **Book** (Many) — One-to-Many relationship

## Tech Stack
- Java 17
- Spring Boot 3.2.0
- Spring MVC (Controllers)
- Spring Data JPA (Repository layer)
- Hibernate (ORM)
- H2 In-Memory Database
- JSP + JSTL (View layer)
- JUnit 5 + Mockito (Testing)
- Maven (Build)

## How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps
```bash
cd library-management
mvn spring-boot:run
```

Then open: **http://localhost:8080**

### H2 Console (DB Browser)
URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:librarydb`
- Username: `sa`
- Password: (empty)

## Application Features

### Books
- `GET /books` — List all books with author info (uses INNER JOIN query)
- `GET /books/new` — Show add book form
- `POST /books/save` — Save new book
- `GET /books/edit/{id}` — Show edit form
- `POST /books/update/{id}` — Update book
- `GET /books/{id}` — View book details

### Authors
- `GET /authors` — List all authors
- `GET /authors/new` — Show add author form
- `POST /authors/save` — Save new author
- `GET /authors/edit/{id}` — Show edit form
- `POST /authors/update/{id}` — Update author
- `GET /authors/{id}` — View author details with their books

## Project Structure
```
src/
├── main/
│   ├── java/com/library/
│   │   ├── LibraryManagementApplication.java  # Main class
│   │   ├── DataInitializer.java               # Seeds 10 Authors + 10 Books
│   │   ├── entity/
│   │   │   ├── Author.java                    # @Entity with @OneToMany
│   │   │   ├── Book.java                      # @Entity with @ManyToOne
│   │   │   └── BookAuthorDTO.java             # DTO for INNER JOIN result
│   │   ├── repository/
│   │   │   ├── AuthorRepository.java          # extends JpaRepository + custom queries
│   │   │   └── BookRepository.java            # extends JpaRepository + INNER JOIN query
│   │   ├── service/
│   │   │   ├── AuthorService.java             # Interface
│   │   │   ├── AuthorServiceImpl.java         # Business logic
│   │   │   ├── BookService.java               # Interface
│   │   │   └── BookServiceImpl.java           # Business logic + ISBN validation
│   │   └── controller/
│   │       ├── HomeController.java
│   │       ├── AuthorController.java          # Spring MVC controller
│   │       └── BookController.java            # Spring MVC controller
│   ├── resources/
│   │   └── application.properties
│   └── webapp/WEB-INF/views/
│       ├── books/
│       │   ├── list.jsp   # Displays inner join result table
│       │   ├── form.jsp   # Add/Edit form
│       │   └── detail.jsp
│       └── authors/
│           ├── list.jsp
│           ├── form.jsp
│           └── detail.jsp
└── test/
    └── java/com/library/
        ├── repository/AuthorRepositoryTest.java  # @DataJpaTest
        └── service/
            ├── BookServiceTest.java              # Mockito tests
            └── AuthorServiceTest.java            # Mockito tests
```

## Running Tests
```bash
mvn test
```

## Key Design Decisions
1. **INNER JOIN Query**: `BookRepository.findAllBooksWithAuthors()` uses JPQL with `INNER JOIN` to return a `BookAuthorDTO` combining both entities.
2. **Exception Handling**: Duplicate ISBN throws `DataIntegrityViolationException`, caught in the controller and displayed to the user.
3. **Validation**: Bean Validation (`@NotBlank`, `@NotNull`, etc.) with `BindingResult` in controllers.
4. **Data Binding**: Spring MVC `@ModelAttribute` + `<form:form>` JSTL tags for two-way data binding.
