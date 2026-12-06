# IssueFlow — Java + React Issue Tracker

A portfolio project demonstrating a REST API and React + TypeScript client for entry-level Java full-stack engineering roles.

## Stack
- Java 17, Spring Boot 3, Spring Web, Spring Data JPA, Bean Validation
- PostgreSQL (with H2 for local quick start)
- React, TypeScript, Vite
- JUnit 5, Mockito, Spring Boot Test

## Features
- Create, list, view, update, and delete issues
- Filter by status and priority; paginated listing
- Request validation and consistent API error responses
- Layered architecture: controller, service, repository, entity, DTO
- JPA persistence with PostgreSQL; H2 profile for quick local testing
- React UI to create and view issues

> Portfolio project. Authentication, authorization, distributed microservices, and cloud deployment are not implemented.

## Run backend
Requires Java 17+ and Maven.
```bash
cd backend
mvn spring-boot:run
```
Default dev profile uses in-memory H2. API: http://localhost:8080/api/issues

For PostgreSQL, set DB_URL, DB_USERNAME, and DB_PASSWORD, then run:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

## Run tests
```bash
cd backend
mvn test
```

## Run frontend
Requires Node.js 18+.
```bash
cd frontend
npm install
npm run dev
```
Vite proxies /api to http://localhost:8080.

## API
| Method | Endpoint | Description |
|---|---|---|
| GET | /api/issues?page=0&size=10&status=OPEN&priority=HIGH | List/filter issues |
| GET | /api/issues/{id} | Get one issue |
| POST | /api/issues | Create issue |
| PUT | /api/issues/{id} | Update issue |
| DELETE | /api/issues/{id} | Delete issue |

## Resume note
List this project after running it locally, testing the endpoints, and being able to explain the controller-service-repository flow, DTO validation, JPA mapping, pagination, and exception handling.
