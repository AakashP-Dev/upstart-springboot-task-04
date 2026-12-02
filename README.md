# upstart-springboot-task-04
# Task 04 — Capstone: Secured API with Docker

## Overview
This repository contains the **Capstone** Spring Boot REST API built for **Task 04** of the Spring Boot Development Internship at UpStartInterns.

The application combines JPA persistence (`Employee` and `Department` Many-to-One mapping), Bean Validation, **Spring Security** route protection, **JUnit 5 + Mockito** service-layer unit tests, and a **multi-stage Docker build** so the entire API runs anywhere as a standalone container.

---

## What Was Implemented & Design Decisions

- **Spring Security Route Protection (`SecurityConfig`):** Configured `SecurityFilterChain` with HTTP Basic Authentication and `BCryptPasswordEncoder` password hashing. Kept `/health` publicly accessible (`permitAll()`) for container health checks while locking `/employees` behind authentication (`authenticated()`), and disabled CSRF so REST clients like Postman can send `POST` requests smoothly.
- **Self-Contained Container Database (H2 + Spring Data JPA):** Switched from an external database to an embedded H2 in-memory database (`jdbc:h2:mem:task04db`) with `spring.jpa.hibernate.ddl-auto=update`. This ensures `docker build` followed by `docker run` works immediately out of the box without requiring external database servers or manual schema scripts.
- **Many-to-One JPA Persistence & Deduplication:** Preserved the `Department` (`deptId`, `deptName`) and `Employee` (`empId`, `empName`, `role`, `department`) entity relationship along with `findByDeptName` deduplication so multiple employees assigned to the same department share a single `deptId`.
- **Service Layer Unit Tests (`EmployeeServiceTest`):** Added isolated unit tests using **JUnit 5** and **Mockito** (`@Mock` and `@InjectMocks`) covering new department creation, existing department reuse, and employee retrieval without starting the web server or database.
- **Multi-Stage `Dockerfile`:** Used a two-stage build (`maven:3.9.6-eclipse-temurin-17` to compile the JAR, followed by lightweight `eclipse-temurin:17-jre` to run `app.jar`) so reviewers do not need Java or Maven installed locally.

---

## API Documentation

### Authentication
- **Public Route:** `GET /health` (No authentication required)
- **Protected Routes:** `POST /employees`, `GET /employees` (Requires **HTTP Basic Auth**)
  - **Username:** `admin`
  - **Password:** `admin123`

### Available Endpoints

| HTTP Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/health` | Public | Verifies that the containerized API is up and running. |
| `POST` | `/employees` | Protected | Validates input, reuses or creates the `Department`, and saves an `Employee`. |
| `GET` | `/employees` | Protected | Returns all persisted employees along with their mapped department names. |

### Sample Request (`POST /employees`)
```json
{
  "empName": "Aakash",
  "role": "Backend Developer",
  "deptName": "Engineering"
}