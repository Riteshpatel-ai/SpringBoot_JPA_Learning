# Spring Boot JPA Practice Workspace

A multi-project Java workspace for learning and practicing Spring Boot + Spring Data JPA with MySQL.

## Included Projects
- [`JPA01`](./JPA01): Student CRUD API (basic JPA + REST)
- [`JPA02`](./JPA02): Entity relationship mapping (`OneToOne`, `OneToMany`, `ManyToOne`, `ManyToMany`)

## Tech Stack (Common)
- Java 21
- Spring Boot 3.5.11
- Spring Data JPA
- Spring Web
- MySQL
- Maven

## Repository Structure
```text
SpringBoot_JPA/
├── JPA01/
├── JPA02/
└── README.md
```

## Quick Start
### 1) Clone the repository
```bash
git clone <your-repo-url>
cd SpringBoot_JPA
```

### 2) Run a module
```bash
cd JPA01
./mvnw spring-boot:run
```
or
```bash
cd JPA02
./mvnw spring-boot:run
```

Windows PowerShell:
```powershell
.\mvnw.cmd spring-boot:run
```

## Notes
- Each project has its own `application.properties` and database name.
- Configure MySQL credentials per your local environment.
- Do not commit sensitive credentials in public repositories.

## Roadmap Ideas
- Add service layer + DTO validation
- Add global exception handling
- Add Swagger/OpenAPI docs
- Add integration tests for repositories/controllers

## Author
Maintained as a Spring Boot JPA learning workspace.
