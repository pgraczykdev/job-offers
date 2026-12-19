# JobOffers

Web application that aggregates job offers for Junior Java Developers. It periodically fetches offers from an external HTTP service, stores the unique ones in MongoDB and shows them on a public website. The same offers are available through a REST API protected with JWT.

## Features

- Public list of job offers with search by title or company
- Offer details with a link to the original offer
- Scheduler fetching new, unique offers every 3 hours
- REST API with registration and JWT authentication
- Offers cached in Redis

## Tech stack

- Java 21, Spring Boot 3.2, Maven
- Thymeleaf, CSS, JavaScript
- MongoDB, Redis
- Spring Security, JWT
- JUnit 5, AssertJ, Testcontainers, WireMock
- Docker Compose

## Getting started

Requirements: JDK 21, Maven and running Docker.

```bash
JWT_SECRET=<your-secret> mvn spring-boot:run
```

This command also starts the containers from [docker-compose.yml](docker-compose.yml). The application does not start without `JWT_SECRET`.

The website is available at http://localhost:8080. If the port is already in use, choose another one with `SERVER_PORT`:

```bash
JWT_SECRET=<your-secret> SERVER_PORT=8090 mvn spring-boot:run
```

### Running the jar

The jar does not start the containers, so they have to be started first:

```bash
mvn -DskipTests package
docker compose up -d
JWT_SECRET=<your-secret> REDIS_PORT=63792 java -jar target/JobOffers-1.0-SNAPSHOT.jar
```

### Sample data

The external offers service is replaced with a WireMock container that returns sample offers from [offers.json](wiremock/mappings/offers.json). The companies are fictional and the links lead to `example.com`. To use another service, change `joboffers.http.client.config` in [application.yml](src/main/resources/application.yml).

## Website

| Page               | Description                                |
|:-------------------|:-------------------------------------------|
| `/`                | List of all offers with search             |
| `/job-offers/{id}` | Details of the offer with the given id     |

## REST API

| Endpoint       | Method | Request                                        | Token | Description                                |
|:---------------|:------:|:-----------------------------------------------|:-----:|:-------------------------------------------|
| `/register`    |  POST  | JSON (`username`, `password`)                  |  No   | Registers a user with a unique username    |
| `/token`       |  POST  | JSON (`username`, `password`)                  |  No   | Returns a token for the registered user    |
| `/offers`      |  GET   | -                                              |  Yes  | Returns all offers                         |
| `/offers/{id}` |  GET   | Path variable (`id`)                           |  Yes  | Returns the offer with the given id        |
| `/offers`      |  POST  | JSON (`company`, `title`, `salary`, `offerUrl`) |  Yes  | Adds an offer with a unique `offerUrl`     |

Example:

```bash
curl -H "Content-Type: application/json" -d '{"username":"user","password":"password"}' http://localhost:8080/register
curl -H "Content-Type: application/json" -d '{"username":"user","password":"password"}' http://localhost:8080/token
curl -H "Authorization: Bearer <token>" http://localhost:8080/offers
```

Swagger UI is available at http://localhost:8080/swagger-ui/index.html.

## Tests

```bash
mvn test
```

This command runs both unit and integration tests. Integration tests need running Docker, because they use Testcontainers.

## Architecture

Modular monolith with hexagonal architecture:

- `domain` - business logic of the `offer`, `offersfetcher` and `loginandregister` modules, available through facades
- `infrastructure` - REST controllers, website controllers (`web`), scheduler, HTTP client, security and cache configuration
- `src/main/resources/templates` - Thymeleaf templates
- `src/main/resources/static` - CSS and JavaScript files
