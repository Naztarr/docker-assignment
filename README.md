# Love Calculator – Docker Assignment

A simple REST API built with **Java 21, Spring Boot and PostgreSQL**. The application calculates a playful compatibility score from two names and stores each calculation in a PostgreSQL database.

This project demonstrates Docker image creation, containerisation, persistent storage with Docker volumes, container networking, and multi-container deployment using Docker Compose.

## 1. Technologies Used

- Java 21
- Spring Boot 4.2.1
- Spring Data JPA
- PostgreSQL 17
- Docker
- Docker Compose
- Maven

## 2. Application Features

- Calculate a compatibility score using two names.
- Save calculation results in PostgreSQL.
- Retrieve all previous calculations.
- Retrieve a specific calculation by its ID.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/love/calculate` | Calculate and save compatibility |
| GET | `/api/love/history` | Retrieve all calculations |
| GET | `/api/love/history/{id}` | Retrieve a calculation by ID |

### Example API Request

```bash
curl -X POST http://localhost:8080/api/love/calculate \
-H "Content-Type: application/json" \
-d '{"firstName":"Chinaza","secondName":"Ada"}'
```

Example response:

```json
{
  "id": 1,
  "firstName": "Chinaza",
  "secondName": "Ada",
  "compatibility": 42,
  "message": "There is room to grow!"
}
```

The compatibility score is generated for demonstration purposes and does not represent actual relationship compatibility.

## 3. Project Structure

```text
love-calculator/
├── src/
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── Dockerfile
├── .dockerignore
├── .gitignore
├── compose.yaml
├── README.md
└── screenshots/
```

## 4. Building the Docker Image

The Dockerfile uses a multi-stage build.

- The first stage uses a Java 21 JDK image to build the application with Maven.
- The second stage uses a smaller Java 21 JRE image to run the packaged application.

Build the image:

```bash
docker build -t love-calculator:1.0 .
```

Verify the image:

```bash
docker images
```

## 5. Running the Application with Docker Compose

The application and PostgreSQL database run in separate containers.

Start the services:

```bash
docker compose up --build -d
```

Check the running containers:

```bash
docker compose ps
```

View application logs:

```bash
docker compose logs app
```

The application is accessible at:

```text
http://localhost:8080
```

PostgreSQL is exposed on host port `5433` and listens on port `5432` inside its container.

To stop the services:

```bash
docker compose down
```

## 6. Docker Volumes and Data Persistence

Docker volumes provide persistent storage for data generated and used by containers.

This project uses a named volume called `love-calculator-data` to store PostgreSQL database files.

The volume is mounted at:

```text
/var/lib/postgresql/data
```

in the PostgreSQL container.

This means database records are retained even when the containers are stopped and removed.

To view Docker volumes:

```bash
docker volume ls
```

To inspect the project volume:

```bash
docker volume inspect love-calculator_love-calculator-data
```

**Persistence test:** A calculation was saved to the database. The containers were stopped and removed using `docker compose down`, then recreated using `docker compose up -d`. The previously saved calculation was still available.

This demonstrates that the named Docker volume preserves database data independently of the database container.

Note: `docker compose down -v` removes the Compose-managed volume and its stored data. Do not use it when you want to preserve your records.

## 7. Container Communication and Docker Networking

Docker Compose creates a bridge network that allows the application and database containers to communicate.

The network is:

```text
love-calculator-network
```

The application connects to PostgreSQL using the database service name `db`:

```text
jdbc:postgresql://db:5432/love_db
```

Docker Compose provides internal DNS resolution, so the application can use `db` as the hostname instead of an IP address or `localhost`.

To inspect Docker networks:

```bash
docker network ls
```

To inspect the project network:

```bash
docker network inspect love-calculator_love-calculator-network
```

## 8. Docker Hub Repository

The Docker image is publicly available on Docker Hub.

**Repository:** https://hub.docker.com/r/naztarr/love-calculator

Pull the image:

```bash
docker pull naztarr/love-calculator:1.0
```

The image can also be run independently, although the complete application requires a PostgreSQL database.

## 9. Running the Application Locally

Requirements:
- Java 21
- Docker Desktop
- Maven wrapper included in the project

To start the complete application and database using Docker Compose:

```bash
docker compose up --build -d
```

To stop the application:

```bash
docker compose down
```

## 10. Screenshots

Screenshots demonstrating the assignment implementation are available in the `screenshots/` directory.

They cover:

- Application build
- Docker image
- Docker Hub repository
- Docker volume
- Docker network
- Docker Compose deployment

---

**GitHub Repository:** https://github.com/Naztarr/docker-assignment

**Docker Hub Repository:** https://hub.docker.com/r/naztarr/love-calculator
