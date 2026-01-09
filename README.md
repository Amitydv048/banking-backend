# 🏦 Banking Backend API

A **secure, transactional banking backend system** built with **Spring Boot 3** and **Spring Security 6**.  
This project demonstrates how to design **financially safe, atomic, and secure REST APIs** following real-world backend engineering practices.

The system supports user authentication, account management, and **guaranteed-consistent fund transfers**, ensuring that money is never lost or duplicated — even under failure conditions.

---

## 🎯 Project Goals

This backend is designed to:

* Guarantee **atomic financial transactions**
* Enforce **strong authentication and authorization**
* Maintain **data integrity at the database level**
* Follow **clean, layered backend architecture**
* Reflect **real banking backend design principles**

---

## 🚀 Key Features

* **Atomic Fund Transfers**  
  All balance updates are executed inside a single database transaction using `@Transactional`, ensuring **ACID compliance**.

* **Stateless JWT Authentication**  
  Uses **Spring Security 6 Lambda DSL** with JWT-based authentication — no server-side sessions.

* **Strict Database Integrity**  
  PostgreSQL schema with foreign keys, constraints, and precise numeric handling for financial data.

* **Clean Layered Architecture**  
  Clear separation between:



* **Secure Password Handling**  
User passwords are hashed using **BCrypt** and never stored in plain text.

---

## 🏗️ System Architecture

```mermaid
graph TD;
  Client([Client / User]) -->|HTTP + JWT| Security[Spring Security Filter Chain];

  subgraph "Spring Boot Application"
      Security -->|Authenticated| Controller[REST Controllers];
      Controller -->|DTOs| Service[Service Layer];

      subgraph "Transactional Business Logic"
          Service -->|"@Transactional"| Transfer[Fund Transfer Logic];
      end

      Transfer -->|Entities| Repository[JPA Repositories];
  end

  Repository -->|SQL| Database[(PostgreSQL)];

  classDef secure fill:#f9f,stroke:#333,stroke-width:2px;
  classDef db fill:#ff9,stroke:#333,stroke-width:2px;

  class Security secure;
  class Database db;
```


🛠️ Tech Stack
Category	Technology
Language	Java 17 (LTS)
Framework	Spring Boot 3.x
Security	Spring Security 6 + JWT
Database	PostgreSQL
ORM	Spring Data JPA (Hibernate)
Build Tool	Maven

⚙️ Getting Started
Prerequisites
Java 17+
PostgreSQL
Maven
1️⃣ Database Setup
Create a PostgreSQL database:
CREATE DATABASE banking_db;
2️⃣ Application Configuration
Update src/main/resources/application.properties:
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
3️⃣ Run the Application
mvn spring-boot:run
The API will start on:
http://localhost:8080
📡 API Overview
🔓 Authentication
Register User (Public)
POST /api/auth/register
{
  "email": "user@example.com",
  "password": "password123",
  "fullName": "John Doe",
  "role": "USER"
}
Login (Public)
POST /api/auth/login
Response
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
🔒 Banking Operations
Transfer Funds (Protected)
POST /api/banking/transfer
Header
Authorization: Bearer <JWT_TOKEN>
Request Body
{
  "sourceAccountNumber": "1111",
  "targetAccountNumber": "2222",
  "amount": 100.00
}
✅ Executed atomically
✅ Balance consistency guaranteed
✅ Rolled back automatically on failure
🧪 Database Seeding (Testing Only)
After registering a user (ID = 1), you may create test accounts:
INSERT INTO accounts (account_number, current_balance, currency, user_id)
VALUES ('1111', 500.00, 'USD', 1);

INSERT INTO accounts (account_number, current_balance, currency, user_id)
VALUES ('2222', 0.00, 'USD', 1);
🔐 Security Notes
All protected endpoints require a valid JWT
Authentication is stateless
Passwords are hashed and salted
Unauthorized access is rejected at the filter level
🔮 Future Enhancements
 Dockerize the application
 Add unit and integration tests (JUnit 5, Mockito)
 Implement Swagger / OpenAPI documentation
 Add optimistic locking for high-concurrency transfers
 Introduce audit logs for financial operations
