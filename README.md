# 📚 OpenShelf — Library Management System

OpenShelf is a backend application built with Java and Spring Boot to manage library operations through RESTful APIs. It provides book inventory management, user authentication, role-based access control, and book issuing and returning functionality.

The project focuses on implementing practical backend concepts, including REST API development, authentication, authorization, relational database persistence, and transactional business logic.

## 🚀 Features

### 1. Authentication & Authorization
- User registration and login.
- JWT-based stateless authentication.
- Password encryption using BCrypt.
- Role-based access control with USER and ADMIN roles.
- Protected endpoints using Spring Security.
- Separate admin registration endpoint protected by the ADMIN role.

### 2. Book Management
- Retrieve all available book records.
- Retrieve an individual book by ID.
- Add new books (Admin only).
- Update book information (Admin only).
- Delete books (Admin only).
- Duplicate book-title checks.

### 3. Book Issuing & Returning
- Issue books to authenticated users.
- Associate borrowing records with users and books.
- Update book inventory when a book is issued or returned.
- Prevent issuing unavailable books.
- Prevent returning the same book multiple times.
- Validate that a book is returned by the user who borrowed it.
- Maintain issue and return records.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4 | Application framework |
| Spring Web MVC | REST API development |
| Spring Security | Authentication and authorization |
| JWT (JJWT 0.13.0) | Token-based authentication |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Dependency management and build |
| Lombok | Boilerplate reduction |

## 🏗️ Architecture

The application follows a layered architecture to separate responsibilities.

```text
Client
  |
  v
REST Controllers
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
PostgreSQL Database
```

**Project structure:**

```text
src/
├── main/
│   ├── java/com/mickey/LibraryManagementApplication/
│   │   ├── controller/
│   │   │   ├── AdminController.java
│   │   │   ├── AuthController.java
│   │   │   ├── BookController.java
│   │   │   └── IssueRecordController.java
│   │   │
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── jwt/
│   │   ├── repository/
│   │   ├── security/
│   │   ├── service/
│   │   └── LibraryManagementApplication.java
│   │
│   └── resources/
│       └── application.yaml
│
└── test/
```

## ⚙️ Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 25
- PostgreSQL
- Git
- Maven (optional, as the project includes Maven Wrapper)

### 1. Clone the repository

```bash
git clone https://github.com/MickeyBro19/OpenShelf.git
```

```bash
cd OpenShelf
```

### 2. Create a PostgreSQL database

Create a database for the application:

```sql
CREATE DATABASE openshelf;
```

### 3. Configure environment variables

Create a `.env` file in the project root directory.

```env
DB=postgresql
DB_PORT=5432
DB_NAME=openshelf
DB_USER=postgres
DB_PASS=your_password

JWT_SECRET=your_secure_base64_secret
JWT_EXPIRATION=86400000
```

Generate a secure JWT secret rather than using a sample value in production.

The application imports this file through Spring Boot's configuration import mechanism.

**Important:** Never commit your `.env` file or expose database credentials and JWT secrets in your repository.

### 4. Run the application

Using Maven Wrapper:

**Windows:**
```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**
```bash
./mvnw spring-boot:run
```

The application will start using the configured database connection.

## 🔗 API Endpoints

### Authentication

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/auth/register` | Register a normal user | Public |
| POST | `/auth/login` | Authenticate and receive JWT | Public |
| POST | `/admin/register` | Register an administrator | ADMIN |

### Book Management

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/books` | Retrieve all books | Authenticated |
| GET | `/api/books/{id}` | Retrieve a book by ID | Authenticated |
| POST | `/api/books` | Add a new book | ADMIN |
| PUT | `/api/books/{id}` | Update book information | ADMIN |
| DELETE | `/api/books/{id}` | Delete a book | ADMIN |

### Issue & Return Management

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/issuerecords/issue/{bookId}` | Issue a book | Authenticated |
| POST | `/api/issuerecords/return/{issueRecordId}` | Return an issued book | Authenticated |

Protected API requests require a JWT access token:

```http
Authorization: Bearer <your_jwt_token>
```

## 🔐 Security Implementation

OpenShelf uses Spring Security with a stateless authentication model.

The authentication workflow:

1. A user registers with their account details.
2. The password is encoded using BCrypt before persistence.
3. The user authenticates with their credentials.
4. Spring Security validates the credentials.
5. A JWT is generated after successful authentication.
6. Subsequent requests include the token in the Authorization header.
7. A custom JWT authentication filter validates the token and establishes the authenticated security context.
8. Role-based authorization determines access to protected operations.

## 🧠 Backend Concepts Practiced

This project provided practical implementation experience with:

- RESTful API design.
- Layered application architecture.
- Dependency injection.
- DTO-based request and response handling.
- Entity relationships and ORM.
- Spring Data JPA repositories.
- JWT authentication.
- Spring Security filter chain.
- Method-level authorization.
- BCrypt password encoding.
- Database transactions.
- Business rule validation.
- Environment-based configuration.

## 🔮 Potential Improvements

Areas planned for further development:

- Global exception handling and standardized API error responses.
- Bean Validation for incoming request DTOs.
- Pagination and sorting for book listings.
- Borrowing history and user-specific issue records.
- Due dates and overdue tracking.
- Concurrent borrowing protection and stronger inventory consistency.
- Automated unit and integration tests.
- Docker and Docker Compose support.
- API documentation using OpenAPI/Swagger.

## 👨‍💻 Author

**Bhaskar Paul (Mickey)**

Java Backend Developer | Spring Boot | PostgreSQL

- GitHub: [MickeyBro19](https://github.com/MickeyBro19)

---

*OpenShelf is a personal backend development project built to explore practical Java, Spring Boot, and database-driven application development.*
