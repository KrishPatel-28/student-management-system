# Student Management System

A RESTful backend application built with **Spring Boot 4.2.0**, **Java 21**, and **PostgreSQL** for managing students, academic departments, and residential addresses. The project implements clean layered architecture, Liquibase database migrations, dual internal/public identifiers (`Long` + `UUID`), multi-language error/validation messaging (i18n), and externalized OpenAPI/Swagger documentation.


---

## Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 4.2.0 (Spring Web MVC, Spring Data JPA / Hibernate, Jakarta Bean Validation)
* **Database & Migrations:** PostgreSQL, Liquibase
* **API Documentation:** Springdoc OpenAPI / Swagger UI (`3.2.1`) with dynamic `swagger.properties`
* **Utilities & Build:** Lombok, Maven

---

## Key Features

* **Dual-Identifier Entity Design:** Uses auto-increment `Long id` primary keys internally for relational joins and indexing while exposing immutable `UUID` identifiers across all public REST endpoints.
* **Relational Mappings:**
  * `Department` (`1:N`) $\rightarrow$ `Student`
  * `Student` (`1:1`, `CascadeType.ALL`, `orphanRemoval = true`) $\rightarrow$ `Address`
* **DTOs & Partial Updates:** Dedicated request, response, and update DTOs (`StudentUpdateDTO`) supporting partial updates without overwriting omitted fields.
* **Pagination & Sorting:** Configurable `pageNo`, `pageSize`, `sortBy`, and `sortDir` query parameters on student listing endpoints.
* **Internationalization (i18n):** Localized validation and exception messages resolved via the `Accept-Language` HTTP header supporting **English (`en`)**, **Hindi (`hi`)**, **Gujarati (`gu`)**, and **Arabic (`ar`)**.
* **Centralized Exception Handling:** Global `@ControllerAdvice` (`ErrorHandlingController`) returning standardized JSON responses via `GenericResponseHandlers`.

---

## Project Structure

```text
src/main/java/com/demo
├── config              # Locale resolution (i18n) and OpenAPI/Swagger configuration
├── controller          # REST controllers for Student, Department, and Address APIs
├── dto                 # Request, Update, and Response DTOs with Jakarta Validation & @Schema
├── exception           # Custom HTTP exceptions and global @ControllerAdvice handler
├── locale              # Locale-aware message resolution service
├── mapper              # Entity-to-DTO and DTO-to-Entity mappers
├── model               # JPA entities (Student, Department, Address) and Division enum
├── repository          # Spring Data JPA repositories with UUID queries & @EntityGraph
├── responseHandler     # Standardized API response builder
└── service             # Service interfaces and @Transactional implementations

src/main/resources
├── db/master           # Liquibase SQL changelogs and db.changelog-master.yaml
├── application.yaml    # Base Spring configuration & property imports
├── application-dev.yaml# Development datasource, JPA validation, and Liquibase config
├── messages*.properties# Localized message bundles (en, hi, gu, ar)
└── swagger.properties  # Externalized Swagger UI descriptions and metadata
```

---

## API Endpoints

### Student APIs (`/api/student`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/student` | Create a new student (with optional nested address) |
| `GET` | `/api/student?uuid={uuid}` | Retrieve a student by public UUID |
| `GET` | `/api/student/getAll` | Retrieve paginated & sorted students (`pageNo`, `pageSize`, `sortBy`, `sortDir`) |
| `PUT` | `/api/student?uuid={uuid}` | Partially update an existing student by UUID |
| `DELETE` | `/api/student?uuid={uuid}` | Delete a student (and orphaned address) by UUID |

### Department APIs (`/api/department`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/department` | Create a new department |
| `GET` | `/api/department?uuid={uuid}` | Retrieve a department by public UUID |
| `GET` | `/api/department/getAll` | Retrieve all departments |
| `GET` | `/api/department/getStudents?uuid={uuid}` | Retrieve all students enrolled in a department |
| `PUT` | `/api/department?uuid={uuid}` | Update a department's name by UUID |
| `DELETE` | `/api/department?uuid={uuid}` | Delete a department by UUID |

### Address APIs (`/api/address`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/address` | Create a new address record |
| `GET` | `/api/address?uuid={uuid}` | Retrieve an address by public UUID |
| `GET` | `/api/address/getAll` | Retrieve all address records |
| `PUT` | `/api/address?uuid={uuid}` | Update an existing address by UUID |
| `DELETE` | `/api/address?uuid={uuid}` | Delete an address by UUID |

---

## Getting Started

### 1. Prerequisites
* **JDK 21**
* **Maven 3.9+**
* **PostgreSQL** running locally on port `5432`

### 2. Database & Environment Configuration
Create a PostgreSQL database named `student_management_system` and configure `src/main/resources/message.yaml`:

```yaml
db:
  url: jdbc:postgresql://localhost:5432/student_management_system
  username: postgres
  password: your_password
  driver: org.postgresql.Driver

profile: dev
```

Liquibase will automatically execute the changelogs in `src/main/resources/db/master/db.changelog-master.yaml` on startup.

### 3. Run the Application

```bash
mvn spring-boot:run
```

The server starts on `http://localhost:8080`.

### 4. Explore Swagger UI & Multi-Language Support
* **Swagger UI:** Open `http://localhost:8080/swagger-ui/index.html`
* **Internationalization:** Pass the `Accept-Language` header in any API request (`en`, `hi`, `gu`, or `ar`) to receive localized validation and error messages:
  ```http
  Accept-Language: gu
  ```

---

## Author

**Krish Patel** — [GitHub](https://github.com/KrishPatel-28)
