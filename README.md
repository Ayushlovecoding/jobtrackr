# JobTrackr — Job Application Tracking System

A production-ready Spring Boot backend for tracking job applications with JWT-based authentication and role-based authorization.

---

## Tech Stack

| Technology           | Version     |
|----------------------|-------------|
| Java                 | 17          |
| Spring Boot          | 3.2.3       |
| Spring Security      | 6.x         |
| Spring Data JPA      | 3.x         |
| Hibernate            | 6.x         |
| MySQL                | 8.x         |
| JWT (jjwt)           | 0.12.5      |
| Lombok               | Latest      |
| Springdoc OpenAPI    | 2.3.0       |
| Maven                | 3.9+        |

---

## Project Structure

```
src/main/java/com/jobtrackr/
├── config/             # Security & Swagger configuration
├── controller/         # REST controllers
├── dto/
│   ├── request/        # Request DTOs with validation
│   └── response/       # Response DTOs
├── entity/             # JPA entities & enums
├── exception/          # Custom exceptions & global handler
├── repository/         # Spring Data JPA repositories
├── security/           # JWT filter, provider, UserDetails
├── service/            # Business logic
├── util/               # Utility classes
└── JobTrackrApplication.java
```

---

## Prerequisites

- **Java 17** (or higher)
- **Maven 3.9+**
- **MySQL 8.x** running on `localhost:3306`

---

## How to Run

### 1. Create MySQL Database

The application auto-creates the database if it does not exist (`createDatabaseIfNotExist=true`), but ensure MySQL is running:

```sql
-- Optional: create manually
CREATE DATABASE jobtrackr_db;
```

### 2. Configure Database Credentials

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/jobtrackr_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: root       # <-- your MySQL username
    password: root       # <-- your MySQL password
```

### 3. Build the Project

```bash
cd JobTrackr
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The server starts on **http://localhost:8080**.

### 5. Access Swagger UI

Open in browser: **http://localhost:8080/swagger-ui.html**

---

## API Endpoints

### Authentication (Public)

| Method | Endpoint             | Description                |
|--------|----------------------|----------------------------|
| POST   | `/api/auth/register` | Register a new user        |
| POST   | `/api/auth/login`    | Login & get JWT token      |

### Job Applications (Requires USER or ADMIN role)

| Method | Endpoint         | Description                              |
|--------|------------------|------------------------------------------|
| POST   | `/api/jobs`      | Add a new job application                |
| GET    | `/api/jobs`      | Get your own job applications (paginated)|
| PUT    | `/api/jobs/{id}` | Update status of your job application    |

### Admin (Requires ADMIN role)

| Method | Endpoint           | Description                              |
|--------|--------------------|------------------------------------------|
| GET    | `/api/admin/users` | Get all registered users                 |
| GET    | `/api/admin/jobs`  | Get all job applications (paginated)     |

---

## Authentication Flow

1. **Register** a user via `POST /api/auth/register`
2. **Login** via `POST /api/auth/login` — receive a JWT token
3. Include the token in all subsequent requests:
   ```
   Authorization: Bearer <your-jwt-token>
   ```

---

## Sample Requests

### Register
```json
POST /api/auth/register
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "secret123"
}
```

### Login
```json
POST /api/auth/login
{
  "email": "john@example.com",
  "password": "secret123"
}
```

### Add Job Application
```json
POST /api/jobs
Authorization: Bearer <token>
{
  "companyName": "Google",
  "jobRole": "Software Engineer",
  "status": "APPLIED",
  "appliedDate": "2026-03-01"
}
```

### Update Job Status
```json
PUT /api/jobs/1
Authorization: Bearer <token>
{
  "status": "INTERVIEW"
}
```

---

## Pagination

Job listing endpoints support pagination via query parameters:

```
GET /api/jobs?page=0&size=10&sort=appliedDate,desc
GET /api/admin/jobs?page=0&size=20&sort=companyName,asc
```

---

## Error Response Format

All errors return a consistent JSON structure:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Email is required; Password is required",
  "timestamp": "2026-03-01 12:00:00"
}
```

---

## Creating an Admin User

By default, all registered users get the `USER` role. To create an admin, insert directly into MySQL:

```sql
INSERT INTO users (name, email, password, role, created_at)
VALUES ('Admin', 'admin@jobtrackr.com',
        '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',  -- BCrypt hash for "admin123"
        'ADMIN', NOW());
```

Or modify `AuthService.register()` to accept a role parameter for bootstrapping.

---

## License

MIT
