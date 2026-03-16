# Pilotes App

REST API built with **Spring Boot 3.3** for managing pilotes orders. Users can place orders, query them by name, and each order automatically expires 15 seconds after creation.

---

## Table of Contents

- [Requirements](#requirements)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Run locally with Maven](#run-locally-with-maven)
  - [Run with Docker](#run-with-docker)
- [Configuration](#configuration)
- [API Reference](#api-reference)
- [Database Console](#database-console)
- [Running Tests](#running-tests)

---

## Requirements

| Tool | Version |
|------|---------|
| Java | 17+ |
| Maven | 3.8+ |
| Docker | 20+ (optional) |

---

## Tech Stack

- **Spring Boot 3.3** — Web, Data JPA, Validation, WebFlux
- **H2** — In-memory relational database
- **Lombok** — Boilerplate reduction (`@Getter`, `@Setter`, etc.)
- **Project Reactor** — Async order expiration via `Mono.delay`
- **JUnit 5** — Unit and integration testing

---

## Project Structure

```
src/main/java/com/pilotes/pilotes_app/
├── PilotesAppApplication.java   # Application entry point
├── controller/
│   └── PilotesController.java   # REST endpoints (/api/pilotes)
├── dao/
│   ├── OrderDao.java            # JPA repository for Order
│   └── UserDao.java             # JPA repository for User
├── dto/
│   ├── OrderDTO.java            # Order response payload
│   └── UserDTO.java             # User response payload
├── model/
│   ├── Order.java               # Order JPA entity (table: orders)
│   └── User.java                # User JPA entity  (table: users)
├── resquest/
│   └── SaveOrderRequest.java    # Validated request body for order creation
└── service/
    └── PilotesServiceImpl.java  # Business logic layer
```

---

## Getting Started

### Run locally with Maven

```bash
# Clone the repository
git clone <repository-url>
cd pilotes-app

# Build and run
./mvnw spring-boot:run
```

The application starts on **http://localhost:8080**.

### Run with Docker

```bash
# Build the image and start the container
docker compose up --build
```

The application will be available on **http://localhost:8080**.

---

## Configuration

Configuration is located in `src/main/resources/application.yml`.

| Property | Default | Description |
|----------|---------|-------------|
| `server.port` | `8080` | HTTP port |
| `spring.datasource.url` | `jdbc:h2:mem:pilotesdb` | In-memory H2 database |
| `spring.h2.console.enabled` | `true` | Enable H2 web console |
| `spring.h2.console.path` | `/h2-console` | H2 console path |

---

## API Reference

All routes are prefixed with `/api/pilotes`.

### Get all users

```
GET /api/pilotes/getAll
```

Returns all registered users with their orders.

**Response `200 OK`:**
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "phone": "555-1234",
    "orders": [
      {
        "id": 1,
        "deliveryAddress": "123 Main St",
        "numberOfPilotes": 5,
        "orderTotal": 6.65,
        "status": false
      }
    ]
  }
]
```

---

### Create an order

```
POST /api/pilotes/saveOrder
Content-Type: application/json
```

**Request body:**
```json
{
  "userId": 1,
  "deliveryAddress": "123 Main St",
  "numberOfPilotes": 5
}
```

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `userId` | Long | Yes | ID of the user placing the order |
| `deliveryAddress` | String | Yes | Delivery address (must not be blank) |
| `numberOfPilotes` | Long | Yes | Number of pilotes (price = quantity × 1.33) |

**Response `200 OK`** — empty body.

> The order is created with `status: true` and automatically set to `status: false` after **15 seconds**.

---

### Search users by name (contains)

```
GET /api/pilotes/containsName/{name}
```

Returns all users whose name **contains** the given substring (case-sensitive).

**Example:** `GET /api/pilotes/containsName/ohn` → returns users with "John", "Johnny", etc.

**Response `200 OK`:** same structure as Get All Users.

---

### Search users by name (starts with)

```
GET /api/pilotes/startsWithName/{name}
```

Returns all users whose name **starts with** the given prefix (case-sensitive).

**Example:** `GET /api/pilotes/startsWithName/Jo` → returns "John", "Jose", etc.

**Response `200 OK`:** same structure as Get All Users.

---

## Database Console

The H2 web console is available at **http://localhost:8080/h2-console** while the application is running.

| Setting | Value |
|---------|-------|
| JDBC URL | `jdbc:h2:mem:pilotesdb` |
| Username | `sa` |
| Password | `password` |

---

## Running Tests

```bash
./mvnw test
```
