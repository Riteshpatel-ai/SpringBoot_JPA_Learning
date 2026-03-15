# JPA01 — Spring Boot JPA Student CRUD API

A clean Spring Boot + Spring Data JPA project focused on basic CRUD operations for `Students` using MySQL.

## Tech Stack
- Java 21
- Spring Boot 3.5.11
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Lombok

## Features
- REST endpoints for students
- Create, read, full update, and partial update support
- JPA repository-based persistence
- Automatic schema update via Hibernate

## Project Structure
```text
src/main/java/com/cfs/JPA01
├── Controller/StudentController.java
├── Entity/Students.java
├── Repo/StudentRepo.java
└── Jpa01Application.java
```

## API Endpoints
Base path: `/students`

- `GET /students` → Fetch all students
- `POST /students` → Create student
- `PUT /students/{id}` → Replace full student record
- `PATCH /students/{id}?firstName=...&lastName=...` → Partial update

### Sample Request (POST)
```json
{
  "firstName": "Ritesh",
  "lastName": "Kumar"
}
```

## Database Configuration
Current config is in `src/main/resources/application.properties` and points to a local MySQL DB named `Student`.

Recommended (before public sharing):
- Move DB credentials to environment variables
- Keep `application.properties` free from plain text secrets

## Run Locally
### Prerequisites
- JDK 21
- MySQL running on localhost:3306
- Maven (or use Maven Wrapper)

### Steps
```bash
# from JPA01 folder
./mvnw spring-boot:run
```
Windows PowerShell:
```powershell
.\mvnw.cmd spring-boot:run
```

## Build & Test
```bash
./mvnw clean test
./mvnw clean package
```

## Learning Focus
This project demonstrates foundational JPA usage with a simple domain model and REST-first CRUD design.
