# Student Management System

A web application to manage students, courses and course enrollments, built with Spring Boot. I am building it to learn Spring Boot and layered application development.

## Features

- Login and logout with Spring Security (BCrypt password hashing)
- Dashboard with student and course counts, top course, monthly enrollments and recent enrollments
- Students: add, view, edit, mark active/inactive, paginated list
- Courses: add, view, edit, mark active/inactive, paginated list
- Enrollment: enroll a student in multiple courses, with a live total fee summary
- Form validation and global exception handling

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.1.2 (Web MVC) |
| Security | Spring Security |
| Persistence | Spring Data JPA (Hibernate), MySQL |
| UI | Thymeleaf, Bootstrap 5 |
| Mapping | ModelMapper |
| Build | Maven |

## Project Structure

```
src/main/java/com/firstproject/studentmanagement
├── config       # Security, ModelMapper, initial data
├── controller   # Handles web requests
├── dto          # Data passed between layers
├── exception    # Global exception handler
├── model        # JPA entities
├── repository   # Database access
└── service      # Business logic
```

Request flow: `Controller → Service → Repository → MySQL`

## Getting Started

### Prerequisites

- JDK 21
- MySQL Server

### Run

1. Clone the repository

   ```bash
   git clone https://github.com/Shahilkumar2110/StudentManagementSystem.git
   cd StudentManagementSystem
   ```

2. Set your database credentials as environment variables

   | Variable | Default |
      |---|---|
   | `DB_URL` | local `studentdb` database (created automatically) |
   | `DB_USERNAME` | `root` |
   | `DB_PASSWORD` | empty |

3. Start the application

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows: `mvnw.cmd spring-boot:run`

4. Open http://localhost:8080/login

A default admin user is created on first run. See `config/DataInitializer.java`.

## Planned Improvements

- Move the default admin password to an environment variable
- Custom exceptions and a 404 page
- Unit and integration tests

## Author

**Shahil Kumar**, B.Tech CSE student