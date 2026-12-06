# First-Java-CRUD-REST

**Student ID:** 71604  
**Student:** Ahafonov Yan, group 2

A Spring Boot CRUD application for managing students, extended with a REST API.
The Vaadin web interface from the original First Java CRUD project still works, and the
REST API and the GUI use the same data (the same `StudentRepository` and H2 database).

## Technologies

- Java 21
- Spring Boot 4 (Spring MVC, Spring Data JPA, Bean Validation)
- Vaadin 25 (graphical interface)
- H2 in-memory database
- Maven

## Project structure

```
src/main/java/com/vistula/crud_project/
├── CrudProjectApplication.java     # entry point
├── Student.java                    # JPA entity: id, name, email, course
├── StudentRepository.java          # Spring Data JPA repository (+ filter by name)
├── MainView.java                   # Vaadin GUI at http://localhost:8080/
├── DataInitializer.java            # sample data inserted at startup
└── api/
    ├── StudentRestController.java  # /api/students endpoints
    ├── InfoController.java         # /api/info
    ├── StudentRequest.java         # JSON body for POST/PUT, with validation
    ├── StudentNotFoundException.java
    └── ApiExceptionHandler.java    # maps errors to 400 / 404 JSON responses
```

## Running the application

Requirements: JDK 21 or newer.

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

Or open the project in IntelliJ IDEA and run `CrudProjectApplication`.

- GUI: http://localhost:8080/
- REST API: http://localhost:8080/api/students

The database is in memory, so data is reset on every restart. Three sample students are added at startup.

Run the automated tests:

```bash
./mvnw test
```

## API endpoints

| Method | Endpoint | Description | Success | Errors |
|---|---|---|---|---|
| GET | `/api/students` | Return all students | 200 OK | |
| GET | `/api/students?name=John` | Filter students by name (partial, case-insensitive) | 200 OK | |
| GET | `/api/students/{id}` | Return a student by ID | 200 OK | 404, 400 |
| POST | `/api/students` | Create a student | 201 Created | 400 |
| PUT | `/api/students/{id}` | Update a student | 200 OK | 400, 404 |
| DELETE | `/api/students/{id}` | Delete a student | 204 No Content | 404 |
| GET | `/api/info` | Application information | 200 OK | |
| GET | `/api/students/statistics` | Number of students (added by partner via PR) | 200 OK | |

Student JSON:

```json
{
  "id": 1,
  "name": "John Smith",
  "email": "john.smith@example.com",
  "course": "Computer Science"
}
```

For POST and PUT, `name`, `email` and `course` are required and `email` must be a valid
email address. Otherwise the API returns **400 Bad Request**:

```json
{
  "timestamp": "2026-12-07T10:15:30Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/students",
  "fieldErrors": {
    "name": "name is required",
    "email": "email must be a valid email address"
  }
}
```

A student that does not exist returns **404 Not Found**:

```json
{
  "timestamp": "2026-12-07T10:15:30Z",
  "status": 404,
  "error": "Not Found",
  "message": "Student with id 9999 not found",
  "path": "/api/students/9999"
}
```

`GET /api/info` response:

```json
{
  "studentId": "71604",
  "applicationName": "First-Java-CRUD-REST",
  "version": "1.0.0"
}
```

## Example requests (curl)

```bash
# all students
curl http://localhost:8080/api/students

# one student
curl http://localhost:8080/api/students/1

# filter by name
curl "http://localhost:8080/api/students?name=John"

# create
curl -i -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Maria Nowak","email":"maria.nowak@example.com","course":"Software Engineering"}'

# update
curl -i -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"John Smith","email":"john.smith@vistula.edu.pl","course":"Artificial Intelligence"}'

# delete
curl -i -X DELETE http://localhost:8080/api/students/2

# error: not found
curl -i http://localhost:8080/api/students/9999

# application info
curl http://localhost:8080/api/info
```

The same requests are in [`api-requests.http`](api-requests.http) for the IntelliJ IDEA HTTP Client.

## Testing and screenshots

The API was tested with the IntelliJ IDEA HTTP Client / curl and with the automated MockMvc
tests in `src/test/java/com/vistula/crud_project/api/StudentRestControllerTests.java`.

Screenshots are in the [`doc`](doc) directory:

- application running locally
- GET, POST, PUT and DELETE requests
- filtering students by name
- error response (404 Not Found)
- statistics endpoint

## Pull Requests

- Partner's PR to this repository (statistics endpoint): https://github.com/vistula-team-project-71604/First-Java-CRUD-REST/pull/1
- My PR to the partner's repository (statistics endpoint): https://github.com/vistula-team-project-72661/First-Java-CRUD-REST/pull/1
