# JPA02 — Spring Boot JPA Relationship Mapping

A Spring Boot project showcasing JPA entity relationships such as `@OneToOne`, `@OneToMany`, `@ManyToOne`, and `@ManyToMany` with MySQL.

## Tech Stack
- Java 21
- Spring Boot 3.5.11
- Spring Web
- Spring Data JPA
- MySQL
- Maven

## Features
- Domain model with multiple entity relationships
- Relationship mapping patterns for real-world schema design
- Repository support for Student and Laptop entities
- Hibernate-driven schema management

## Relationship Overview
- `Students` ↔ `Laptop`: One-to-One
- `Teacher` → `Students`: One-to-Many
- `Students` → `Teacher`: Many-to-One
- `Students` ↔ `Courses`: Many-to-Many

## Project Structure
```text
src/main/java/com/cfs/JPA02
├── Controller/StudentControllerr.java
├── Entity/
│   ├── Students.java
│   ├── Laptop.java
│   ├── Teacher.java
│   └── Courses.java
├── Repo/
│   ├── StudentRepo.java
│   └── LaptopRepo.java
└── Jpa02Application.java
```

## Database Configuration
Current config is in `src/main/resources/application.properties` and points to local MySQL DB `CourseManagement`.

Recommended (before public sharing):
- Replace plain DB credentials with environment variables or profile-based config
- Keep secrets out of version control

## Run Locally
### Prerequisites
- JDK 21
- MySQL running on localhost:3306
- Maven (or use Maven Wrapper)

### Steps
```bash
# from JPA02 folder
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
This module is focused on mastering entity relationship modeling and serialization handling with JPA.
