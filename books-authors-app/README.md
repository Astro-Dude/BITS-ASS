# Books & Authors — Spring Boot Assignment

A full Spring Boot 3.x application that manages two related entities (`Author` and `Book`) with Create, Read and Update operations, JSP views, JPA repositories with a custom inner-join query, sample data seeding, integrity-violation handling, and JUnit + Mockito tests.

## Tech stack

- Spring Boot 3.2 (Spring MVC, Spring Data JPA, Validation)
- JSP + JSTL (Jakarta) with embedded Tomcat + Jasper
- H2 in-memory database
- JUnit 5 + Mockito + AssertJ
- Maven

## Run it

Requires JDK 17 and Maven 3.8+.

```bash
mvn spring-boot:run
```

Then open <http://localhost:8080/books>. The H2 console is at `/h2-console` (JDBC URL `jdbc:h2:mem:booksdb`, user `sa`, no password).

## Run the tests

```bash
mvn test
```

14 tests across `BookRepositoryTest`, `BookServiceTest`, and `AuthorServiceTest`.

## Features

- 10 authors and 10 books seeded automatically at startup (`config/DataSeeder.java`)
- One-to-many relationship: `Author 1—* Book` mapped with `@OneToMany` / `@ManyToOne`
- Custom inner-join JPQL query in `BookRepository.findBookAuthorJoin()` rendered on the books page
- `DataIntegrityViolationException` (e.g. duplicate author name or ISBN) caught in controllers and surfaced as a styled flash message
- Global `@ControllerAdvice` fallback for unexpected errors
- Styled JSP views (`webapp/WEB-INF/views/`) with a single CSS file (`webapp/resources/css/styles.css`)

## Submission artefacts

- `docs/Books_Authors_Submission.pdf` — the assignment write-up with explanation and embedded screenshots
- `docs/screenshots/` — individual PNGs captured via Playwright
- `docs/submission.html` — source HTML used to render the PDF
