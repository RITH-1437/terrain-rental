# Terrain Rental System

REST API for terrain listings, images, bookings, payments, reviews, and favorites built with **Spring Boot 4.1.0**, **Java 21**, **Spring Data JPA**, and **MySQL 8.4** (with Docker Compose + Nginx load balancing).

## Tech Stack

- Java 21 / Spring Boot 4.1.0
- Spring Web MVC & Spring Data JPA
- MySQL 8.4 (H2 in-memory MySQL mode for tests)
- Lombok
- Docker Compose (`web1`, `web2`, Nginx load balancer, MySQL 8.4, phpMyAdmin)

## Run Locally

### Prerequisites
- Java 21+
- MySQL 8.x (or Docker)

### Configure & Run
```bash
cp .env.example .env
./mvnw spring-boot:run
```

On Windows:
```powershell
mvnw.cmd spring-boot:run
```

### Run Tests (uses H2 in-memory database)
```bash
./mvnw test
```

## Run with Docker Compose

```bash
docker compose up -d --build
```

Services:
- Load-balanced API (`nginx`): `http://localhost:8090`
- MySQL (`host:3307` → `container:3306`)
- phpMyAdmin: `http://localhost:8085`

## API Endpoints

- `GET/POST /api/terrains`, `GET/PUT/DELETE /api/terrains/{id}`
- `GET/POST/PUT/DELETE /api/terrain-images`
- `GET/POST/PUT/DELETE /api/bookings`
- `GET/POST/PUT/DELETE /api/payments`
- `GET/POST/PUT/DELETE /api/reviews`
- `GET/POST/PUT/DELETE /api/favorites`
