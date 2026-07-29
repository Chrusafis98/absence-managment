# Student Absence Management System

Student Absence Management System is a Spring Boot 3 / Java 17 REST API for managing student absences across academic modules. It supports student and module CRUD, module enrollment, session management, absence recording, unjustified/justified absence workflow, and reporting endpoints for absence summaries and at-risk students.
The application solves a common academic problem: manual attendance and absence tracking is time-consuming and error-prone. This system centralizes the data and provides structured reports so teachers can quickly identify students with unusually high absence rates.

## 1. Project overview

This project follows the academic project specification for TechPro and implements a backend service that can be consumed by a frontend administration dashboard. The application exposes a REST API documented through Swagger UI and can be run either locally or via Docker Compose.

### Main capabilities
- Student management
- Module management
- Instructor assignment to modules
- Enrollment management
- Session management by module
- Absence recording and justification workflow
- Reporting endpoints for absence summaries and at-risk students
- OpenAPI / Swagger documentation

## What this application does
This project is a backend web application for managing student absenteeism in academic modules. It allows a teacher or administrator to:
- register students
- create and manage academic modules
- assign instructors to modules
- enroll students into modules
- create class sessions
- record absences or attendance
- justify absences
- generate reports about absence rates and at-risk students

In simple terms, the application digitizes the process of tracking who was absent, which course they belong to, and how often the absence rate is becoming concerning.

## 2. Technology stack
- Java 17
- Spring Boot 3.2.x
- Maven
- Spring Data JPA / Hibernate
- PostgreSQL 15
- Docker Compose
- Springdoc OpenAPI / Swagger UI

## 3. Project structure

```text
absence-management/
├── db/
│   └── init/
│       ├── 01_schema.sql
│       └── 02_seed.sql
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── gr/techpro/absence/
│   │   └── resources/
│   │       └── application.yml
├── Dockerfile
├── docker-compose.yml
├── .env
├── pom.xml
└── README.md
```

## 4. Prerequisites

Before running the application, make sure you have:
- Java 17+
- Maven 3.8+
- Docker Desktop installed and running (for containerized execution)
- PostgreSQL (optional if you run locally without Docker)

## 5. Running the application

### Option A: Run locally
1. Make sure PostgreSQL is available and the datasource environment variables are set.
2. Run the app:

```bash
mvn spring-boot:run
```

3. Open Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

### Option B: Run with Docker Compose
1. Ensure Docker Desktop is running.
2. From the project root, start the stack:

```bash
docker compose up --build
```

3. Access the services:
- Application: http://localhost:8080/swagger-ui.html
- pgAdmin: http://localhost:5050
- OpenAPI docs: http://localhost:8080/api-docs

To stop and clean up:

```bash
docker compose down --volumes --remove-orphans
```

## 6. Environment variables

The application reads configuration from the root [.env](.env) file.

| Variable | Description | Default |
| --- | --- | --- |
| DB_NAME | PostgreSQL database name | absence_db |
| DB_USER | PostgreSQL user | absence_user |
| DB_PASSWORD | PostgreSQL password | secret123 |
| DB_PORT | Host port for PostgreSQL | 5432 |
| APP_PORT | Host port for the Spring Boot app | 8080 |
| PGADMIN_EMAIL | pgAdmin admin email | admin@admin.com |
| PGADMIN_PASSWORD | pgAdmin admin password | admin |
| PGADMIN_PORT | Host port for pgAdmin | 5050 |
| ABSENCE_THRESHOLD | Default at-risk percentage threshold | 33 |

> The Docker Compose file maps these values into the Spring Boot container and database container automatically.

## 7. Database initialization

Database schema and seed data are placed in:
- [db/init/01_schema.sql](db/init/01_schema.sql)
- [db/init/02_seed.sql](db/init/02_seed.sql)

The schema is loaded automatically by PostgreSQL when the database container is initialized for the first time.

## 8. API overview

All endpoints are under the `/api` prefix.

### Student endpoints
- `POST /api/students`
- `GET /api/students`
- `GET /api/students/{id}`
- `PUT /api/students/{id}`
- `DELETE /api/students/{id}`

### Module endpoints
- `POST /api/modules`
- `GET /api/modules`
- `GET /api/modules/{id}`
- `PUT /api/modules/{id}`
- `DELETE /api/modules/{id}`
- `POST /api/modules/{moduleId}/instructors/{instructorId}`

### Instructor endpoints
- `POST /api/instructors`
- `GET /api/instructors`
- `GET /api/instructors/{id}`
- `PUT /api/instructors/{id}`
- `DELETE /api/instructors/{id}`

### Enrollment endpoints
- `POST /api/enrollments`
- `GET /api/enrollments/{id}`
- `DELETE /api/enrollments/{id}`

### Session endpoints
- `POST /api/sessions/{id}/sessions`
- `GET /api/sessions/{id}/sessions`

### Absence endpoints
- `POST /api/absences`
- `GET /api/absences/{id}`
- `PATCH /api/absences/{id}/justify`
- `GET /api/absences`

### Report endpoints
- `GET /api/reports/student/{studentId}/module/{moduleId}`
- `GET /api/reports/module/{moduleId}/at-risk`
- `GET /api/reports/module/{moduleId}/stats`


## 9. Main features
### Student management
- Create, fetch, update, and delete students
- Store student personal data, email, student number, and enrollment date

### Module management
- Create and manage academic modules
- Include module code, title, credits, semester, and academic year
- Assign instructors to modules

### Enrollment management
- Connect a student to one or more modules
- Prevent duplicate enrollments in the same module

### Session management
- Add sessions for each module
- Specify date, time, topic, and session type

### Absence tracking
- Record absence or presence for a specific enrollment and session
- Justify absences with a reason
- Prevent duplicate absence entries for the same enrollment/session

### Reporting
- Show a student’s absence summary for a particular module
- Identify students at risk based on a configurable threshold
- Produce module-level statistics such as the worst-performing session and the student with the highest absence count

## 10. Example curl commands

### Create a student
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Alice","lastName":"Smith","email":"alice@example.com","studentNumber":"S1001","enrollmentDate":"2025-09-01"}'
```

### Create a module
```bash
curl -X POST http://localhost:8080/api/modules \
  -H "Content-Type: application/json" \
  -d '{"code":"CS101","title":"Computer Science Basics","credits":6,"semester":"FALL","academicYear":2025}'
```

### Enroll a student in a module
```bash
curl -X POST http://localhost:8080/api/enrollments \
  -H "Content-Type: application/json" \
  -d '{"studentId":1,"moduleId":1}'
```

### Record an absence
```bash
curl -X POST http://localhost:8080/api/absences \
  -H "Content-Type: application/json" \
  -d '{"enrollmentId":1,"sessionId":1,"status":"ABSENT","justified":false}'
```

### Get absences for a student and module
```bash
curl "http://localhost:8080/api/absences?studentId=1&moduleId=1"
```

### Get an at-risk report for a module
```bash
curl "http://localhost:8080/api/reports/module/1/at-risk?threshold=33"


```

## 11. Swagger / API documentation

Swagger UI is available at:
- http://localhost:8080/swagger-ui.html

OpenAPI JSON is available at:
- http://localhost:8080/api-docs

## 12. Docker support
The project can be run using Docker Compose.
- The database runs as PostgreSQL in a container
- The Spring Boot app runs in another container
- pgAdmin is also included for database inspection

This makes the project easy to deploy and test in a controlled environment.


## 13. Notes

- The application uses PostgreSQL initialization scripts located under [db/init](db/init).
- The Swagger UI is exposed without authentication.
- The at-risk threshold is configurable through the `ABSENCE_THRESHOLD` environment variable.

## 14. Why this project is important
This project demonstrates practical full-stack backend development skills using:
- RESTful API principles
- object-relational mapping with JPA
- relational database design
- business rule validation
- deployment with Docker
- API documentation with Swagger

## 15. Future improvements
Possible enhancements include:
- authentication and role-based access control
- frontend dashboard for teachers
- email notifications for repeated absences
- PDF or Excel export of reports
- advanced analytics and charts
#   a b s e n c e - m a n a g m e n t  
 #   a b s e n c e - m a n a g m e n t  
 