# 🏦 Banking Backend API

A secure, transactional banking backend built with **Spring Boot 3** and **Spring Security 6**. This application handles atomic fund transfers, user management, and idempotent financial tracking using a robust REST API architecture.

<br>

## 🚀 Key Features

* **Atomic Transactions:** Uses `@Transactional` to ensure money never "disappears" during transfers, even if the system crashes.
* **State-of-the-Art Security:** Implements **Stateless JWT Authentication** with the latest Spring Security 6 Lambda DSL.
* **Database Integrity:** Relational schema designed in **PostgreSQL** with foreign keys and strict constraints.
* **Clean Architecture:** Strict separation of concerns (Controllers → Services → Repositories → Entities).
* **Secure Password Storage:** Uses **BCrypt** hashing for all user credentials.

<br>

## 🏗️ System Architecture

```mermaid
graph TD;
    Client([User / Client]) -->|HTTP Request + JWT| Security[Security Filter Chain];
     
    subgraph "Application Layer (Spring Boot)"
        Security -->|Authenticated| Controllers[REST Controllers];
        Controllers -->|DTOs| Service[Service Layer];
         
        subgraph "Business Logic"
            Service -->|"@Transactional"| Logic[Atomic Transfer Logic];
        end
         
        Logic -->|Entities| Repository[JPA Repositories];
    end
     
    Repository -->|SQL| Database[(PostgreSQL Database)];

    classDef secure fill:#f9f,stroke:#333,stroke-width:2px;
    classDef db fill:#ff9,stroke:#333,stroke-width:2px;
    class Security secure;
    class Database db;
```

<br>

## 🛠️ Tech Stack

| Component | Technology |
| :--- | :--- |
| **Language** | Java 17 (LTS) |
| **Framework** | Spring Boot 3.x |
| **Security** | Spring Security 6 (JWT) |
| **Database** | PostgreSQL |
| **ORM** | Spring Data JPA (Hibernate) |
| **Build Tool** | Maven |

---

## ⚙️ Getting Started

### Prerequisites
* Java 17 or higher
* PostgreSQL installed locally
* Maven

### 1. Database Setup
Create a local PostgreSQL database named `banking_db`:

```sql
CREATE DATABASE banking_db;
```

### 2. Configuration
Update `src/main/resources/application.properties` with your credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

---

## 📡 API Documentation

### 1. User Registration (Public)
**Endpoint:** `POST /api/auth/register`

```json
{
  "email": "user@example.com",
  "password": "password123",
  "fullName": "John Doe",
  "role": "USER"
}
```

### 2. Login (Public)
**Endpoint:** `POST /api/auth/login`

**Response:** Returns a JWT Token.
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 3. Transfer Funds (Protected)
**Endpoint:** `POST /api/banking/transfer`

**Header:** `Authorization: Bearer <YOUR_TOKEN>`

```json
{
  "sourceAccountNumber": "1111",
  "targetAccountNumber": "2222",
  "amount": 100.00
}
```

---

## 🧪 Database Seeding (For Testing)

After registering your first user (ID 1), you can seed accounts directly via SQL to test transfers:

```sql
INSERT INTO accounts (account_number, current_balance, currency, user_id) 
VALUES ('1111', 500.00, 'USD', 1);

INSERT INTO accounts (account_number, current_balance, currency, user_id) 
VALUES ('2222', 0.00, 'USD', 1);
```

---

## 🔮 Future Improvements

- [ ] Dockerize the application for easy deployment.
- [ ] Add Unit Tests with JUnit 5 and Mockito.
- [ ] Implement Swagger/OpenAPI documentation.
