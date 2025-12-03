#  Student Evaluation Platform

This repository contains the backend and deployment configuration for the **Student Evaluation Platform**, a Spring Boot application designed to manage course enrollment, professor assignments, and student evaluation submissions.

The application is containerized using **Docker Compose** for easy setup and uses **MySQL** for persistence, managed with **Flyway** for database migration.

---

## Technologies Used

The Student Evaluation Platform is built using modern Java and containerization tools:

* **Backend Framework:** Spring Boot (Java 17+) for rapid, production-ready RESTful services.
* **Containerization:** Docker and Docker Compose for defining and running the multi-container application stack.
* **Database:** MySQL 8.0 for robust relational data persistence.
* **Database Migration:** Flyway for version-controlling the database schema.
* **Build Tool:** Maven 3.9 for dependency management and project building.
* **Templating:** Thymeleaf for server-side rendering of web pages.

---

## Quick Start (Docker Compose)

The fastest way to get the entire application stack (MySQL database + Spring Boot application) running is by using Docker Compose.

### Prerequisites

* **Docker:** Ensure Docker Desktop (or Docker Engine) is installed and running.
* **Git:** Basic knowledge of Git for cloning the repository.

### Setup Steps

1. **Clone the Repository**

```bash
git clone [YOUR_REPOSITORY_URL]
cd StudentEval
```

2. **Build and Run the Services**

```bash
docker compose up --build
```

> The `--build` flag compiles the Java application and builds the Docker image for the first time. The initial build may take a few minutes as it downloads base images and resolves dependencies.

3. **Access the Application**

* **Frontend (Browser):** [http://localhost:8080](http://localhost:8080)
* **MySQL Database:** Accessible externally at `localhost:3306` (for tools like DBeaver or MySQL Workbench).

4. **Stopping the Services**

* Stop and remove containers, networks, volumes (database persists):

```bash
docker compose down
```

* Stop and remove all data (including `db-data` volume):

```bash
docker compose down -v
```

---

## Configuration Details

The core environment is defined in three files: `docker-compose.yml`, `application.yml`, and `Dockerfile`.

### docker-compose.yml

| Service                  | Image/Source            | Description               | Ports     |
| ------------------------ | ----------------------- | ------------------------- | --------- |
| db                       | mysql:8.0               | The MySQL database server | 3306:3306 |
| student-eval-application | (Built from Dockerfile) | The Spring Boot backend   | 8080:8080 |

### application.yml (Database Connection)

The application uses Docker's internal networking for service resolution:

```yaml
spring:
  datasource:
    # Uses the service name 'db' as the hostname
    url: jdbc:mysql://db:3306/studentevaldb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
    username: springuser
    password: springpass
```

> `allowPublicKeyRetrieval=true` is needed for newer MySQL 8 Docker images to avoid authentication issues with the JDBC driver.

### Dockerfile (Optimized Build)

The application uses a **multi-stage build** for optimized container size.

* **Build stage:** `maven:3.9.6-eclipse-temurin-17` compiles the code and caches dependencies (`mvn dependency:go-offline`).
* **Final stage:** Lightweight JRE image (`eclipse-temurin:17-jre-focal`) minimizes the final image size and attack surface.

---

## Development

### Running the Application Locally (Without Docker)

1. **Start MySQL:**

```bash
docker compose up db
```

2. **Update Config:**
   Ensure `application.yml` points to your local MySQL host (`localhost:3306`) instead of `db:3306`.

3. **Run Application:**
   Execute the `main` method in `StudentEvalApplication.java`.

### Database Migrations (Flyway)

* Place migration files in `src/main/resources/db/migration/` using the standard naming convention (e.g., `V1__init_schema.sql`).
* Flyway automatically applies any pending migrations on startup.
