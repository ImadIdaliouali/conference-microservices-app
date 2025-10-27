# Conference Microservices Application

A comprehensive microservices-based conference management system built with Spring Boot and Angular.

## 🏗️ Architecture

This application follows a microservices architecture with the following components:

### Backend Services

- **Eureka Server** (Port 8761) - Service discovery and registration
- **Config Server** (Port 8888) - Centralized configuration management
- **API Gateway** (Port 8080) - Single entry point with JWT authentication
- **Auth Service** (Port 8083) - JWT-based authentication and user management
- **Conference Service** (Port 8082) - Conference and review management
- **Keynote Service** (Port 8081) - Keynote speaker management

### Frontend

- **Conference Client** - Angular 18 application for managing conferences, keynotes, and reviews

## 🚀 Technologies

### Backend
- Java 17
- Spring Boot 3.5.6
- Spring Cloud (Eureka, Config, Gateway)
- Spring Security with JWT
- Spring Data JPA
- H2 Database
- MapStruct
- OpenFeign
- Maven

### Frontend
- Angular 18
- TypeScript
- RxJS
- Angular Router

## 📋 Prerequisites

- Java 17 or higher
- Node.js 18 or higher
- Maven 3.6+
- Git

## 🛠️ Setup & Running

### 1. Clone the repository

```bash
git clone git@github.com:ImadIdaliouali/conference-microservices-app.git
cd conference-microservices-app
```

### 2. Start Backend Services

Start services in the following order:

```bash
# 1. Config Service
cd config-service
./mvnw spring-boot:run

# 2. Eureka Server
cd ../eureka-server
./mvnw spring-boot:run

# 3. Auth Service
cd ../auth-service
./mvnw spring-boot:run

# 4. Conference Service
cd ../conference-service
./mvnw spring-boot:run

# 5. Keynote Service
cd ../keynote-service
./mvnw spring-boot:run

# 6. API Gateway
cd ../gateway-service
./mvnw spring-boot:run
```

### 3. Start Frontend

```bash
cd conference-client
npm install
npm start
```

Access the application at: `http://localhost:4200`

## 📊 Service Endpoints

| Service | Port | URL |
|---------|------|-----|
| Eureka Server | 8761 | http://localhost:8761 |
| Config Server | 8888 | http://localhost:8888 |
| API Gateway | 8080 | http://localhost:8080 |
| Auth Service | 8083 | http://localhost:8083 |
| Conference Service | 8082 | http://localhost:8082 |
| Keynote Service | 8081 | http://localhost:8081 |
| Angular Client | 4200 | http://localhost:4200 |

## 🔑 Authentication

The application uses JWT-based authentication. Default test users are created on startup.

Access H2 Console for Auth Service: `http://localhost:8083/h2-console`

## 🌟 Features

### Conference Management
- Create, read, update, and delete conferences
- Support for different conference types
- Conference details with dates and descriptions

### Keynote Management
- Manage keynote speakers
- Link keynotes to conferences
- Track keynote details and affiliations

### Review System
- Add reviews for conferences
- Rating system
- Review management

### Security
- JWT authentication
- Protected API endpoints
- Gateway-level security

### Inter-Service Communication
- Feign clients for service-to-service calls
- Eureka service discovery
- Load balancing

## 📁 Project Structure

```
conference-microservices-app/
├── auth-service/           # Authentication service
├── conference-service/     # Conference and review management
├── keynote-service/        # Keynote speaker management
├── config-service/         # Configuration server
├── eureka-server/          # Service registry
├── gateway-service/        # API Gateway
├── conference-client/      # Angular frontend
└── config-repo/            # Configuration files
```

## 👨‍💻 Author

**ImadIdaliouali**
- Email: imadidaliouali@gmail.com
- GitHub: [@ImadIdaliouali](https://github.com/ImadIdaliouali)
