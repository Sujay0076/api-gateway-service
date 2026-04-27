# Smart API Gateway Service

A production-style API Gateway built using Spring Boot that manages and secures API traffic between clients and backend services.

---

#  Features

* API Key Authentication
* Client ID Validation
* Rate Limiting
* Request Caching
* Circuit Breaker
* Request Logging
* Metrics Monitoring
* Swagger API Documentation
* Docker Support
* Database Integration using JPA

---

#  Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* MySQL
* Swagger / OpenAPI
* Docker
* Maven

---

#  Project Structure

```text
src/main/java
│
├── authentication
├── cache
├── circuitbreaker
├── config
├── controller
├── dataloader
├── entity
├── filter
├── metrics
├── repository
├── service
├── serviceImpl
```

---

#  Core Flow

1. Client sends request.
2. Gateway validates API Key and Client ID.
3. Gateway checks cache.
4. Gateway applies rate limiting.
5. Gateway forwards request to service.
6. Circuit breaker handles failures.
7. Request logs and metrics are stored.
8. Response is returned to client.

---

#  Authentication Headers

Required headers:

```text
X-API-KEY
X-Client-Id
```

---

#  Swagger Documentation

Run application and access:

```text
http://localhost:8081/swagger-ui/index.html
```

---

#  Docker Setup

### Build Jar

```bash
mvnw.cmd clean package
```

### Build Docker Image

```bash
docker build -t smart-gateway .
```

### Run Docker Container

```bash
docker run -p 8081:8081 smart-gateway
```

---

#  Sample Endpoints

### User Profile

```text
GET /api/user/profile
```

### Metrics

```text
GET /api/metrics
```

### Test Endpoint

```text
GET /api/test
```

---

#  Metrics Collected

* Total Requests
* Allowed Requests
* Blocked Requests
* Request Duration
* Status Codes

---

#  Future Improvements

* JWT Authentication
* Redis Cache
* Distributed Rate Limiter
* API Gateway Dashboard
* Kubernetes Deployment

---

#  Author

**Sujay0076**

GitHub: https://github.com/Sujay0076
