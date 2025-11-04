# Resilient Service – Spring Boot with Resilience4j

This project demonstrates how to build a **resilient Spring Boot microservice** using **Resilience4j** features such as **Retry**, **Circuit Breaker**, and **Rate Limiter**.

## Requirements

- Java 25+
- Maven
- Docker
- Docker Compose

## How to Run

### 1. Build the Project

Before running with Docker, build the JAR file using Maven:

```bash
cd resilient-server
mvn clean package
```

### 2. Run with Docker Compose

Go back to the root directory and start the service:

```bash
cd ..
docker-compose up --build
```

### 3. Verify

Once the container is running, you can test the different resilience features using the following endpoints:

#### 🔁 Retry

- **Unstable API:** [http://localhost:8080/retry/unstable](http://localhost:8080/retry/unstable)
- **Error API:** [http://localhost:8080/retry/error](http://localhost:8080/retry/error)
  - Both endpoints use Resilience4j Retry with fallback behavior.

#### ⚡ Circuit Breaker

- **Circuit Breaker Test:** [http://localhost:8080/circuit-breaker](http://localhost:8080/circuit-breaker)
  - Demonstrates automatic failure detection and temporary blocking of external calls.

#### 🚦 Rate Limiter

- **Rate-Limited Endpoint:** [http://localhost:8080/rate-limited](http://localhost:8080/rate-limited)
  - Try sending multiple requests quickly — after exceeding the configured rate limit, you’ll receive a `429 Too Many Requests` response.

### 4. Run Tests

Alternatively, you can verify the behavior by running the included test classes:

```bash
mvn test
```

### 5. Stop

To stop all containers:

```bash
docker-compose down
```

## Notes

- The project uses **Resilience4j** annotations:

  - `@Retry` for retrying failed operations
  - `@CircuitBreaker` for handling repeated failures gracefully
  - `@RateLimiter` for limiting excessive requests

- You can test endpoints directly via browser or using tools like **curl** or **Postman**.
- All configuration is defined in the `application.yaml` file and can be customized for retry counts, wait durations, or rate limits.
