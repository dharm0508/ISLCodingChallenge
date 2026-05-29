# ISLCodingChallenge

````md
# Task Management API

A simple Spring Boot REST API for managing tasks with CRUD operations, pagination, filtering, validation, H2 in-memory database, and unit testing.

---

# Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database
- Maven
- JUnit 5
- Mockito
- Lombok

---

# Features

- Create Task
- Get Task by ID
- Update Task
- Delete Task
- Get All Tasks
- Pagination Support
- Filter Tasks by Status
- Validation Handling
- Global Exception Handling
- H2 Database Integration
- Unit & Controller Test Cases

---

# Task Model

| Field | Type | Description |
|---|---|---|
| id | String | Auto-generated unique identifier |
| title | String | Required |
| description | String | Optional |
| status | Enum | PENDING, IN_PROGRESS, DONE |
| dueDate | LocalDate | Required & future date |

---

# API Endpoints

## Create Task

```http
POST /tasks
````

### Request Body

```json
{
  "title": "Complete Assignment",
  "description": "Spring Boot coding task",
  "status": "PENDING",
  "dueDate": "2026-06-10"
}
```

### Response

```json
{
  "id": "1",
  "title": "Complete Assignment",
  "description": "Spring Boot coding task",
  "status": "PENDING",
  "dueDate": "2026-06-10"
}
```

---

## Get Task By ID

```http
GET /tasks/{id}
```

Example:

```http
GET /tasks/1
```

---

## Update Task

```http
PUT /tasks/{id}
```

### Request Body

```json
{
  "title": "Updated Task",
  "description": "Updated Description",
  "status": "IN_PROGRESS",
  "dueDate": "2026-06-15"
}
```

---

## Delete Task

```http
DELETE /tasks/{id}
```

Returns:

```http
204 NO CONTENT
```

---

## Get All Tasks

```http
GET /tasks
```

---

## Get Tasks with Pagination

```http
GET /tasks?page=0&size=5
```

---

## Filter Tasks By Status

```http
GET /tasks?status=PENDING&page=0&size=5
```

---

# Validation

The application validates:

* Title is mandatory
* Due date is mandatory
* Due date must be in the future

Example validation annotations used:

```java
@NotBlank
@Future
@NotNull
```

---

# H2 Database Configuration

## H2 Console URL

Open in browser:

```text
http://localhost:8080/h2-console
```

## H2 Login Details

| Property | Value              |
| -------- |--------------------|
| JDBC URL | jdbc:h2:mem:taskdb |
| Username | sa                 |
| Password | (leave empty)      |

---

# Sample H2 Query

```sql
SELECT * FROM TASK;
```

---

# Application Properties

```properties
spring.application.name=task.management

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

spring.datasource.url=jdbc:h2:mem:taskdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# Running the Application

## Clone Repository

```bash
git clone <git clone https://github.com/dharm0508/ISLCodingChallenge.git>
```

## Build Project

```bash
mvn clean install
```

## Run Application

```bash
mvn spring-boot:run
```

Application runs on:

```text
http://localhost:8080
```

---

# Running Tests

Run all test cases:

```bash
mvn test
```

---

# Test Endpoints from postman

Import below attached collection into the postman

PFA - location - task.management/src/main/resources/Task_API.postman_collection.json

Update the base url - http://localhost:8080/.

Create the entry in DB

Update the taskId - "id"


# Test Coverage

The project includes:

* Service Layer Unit Tests
* Controller Layer Tests
* Mockito-based Unit Testing


---

# Author

Dharmendra

```
```
