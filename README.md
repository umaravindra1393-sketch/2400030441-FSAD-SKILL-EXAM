# 📦 Order Management System
### Spring Boot REST API with JPA | KL University — FSAD Assignment

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Entity Details](#entity-details)
- [API Endpoints](#api-endpoints)
- [Database Configuration](#database-configuration)
- [How to Run](#how-to-run)
- [Testing with Postman](#testing-with-postman)
- [Author](#author)

---

## 📌 Project Overview

This project is a **Spring Boot REST API** application developed as part of a university assignment. It demonstrates the implementation of **JPA (Java Persistence API)** with a **MySQL database** to perform operations on an `Order` entity.

The application exposes RESTful endpoints using **HTTP POST** and **GET** methods to:
1. **Add a new Order** — `POST /api/orders/add`
2. **Retrieve all Orders** — `GET /api/orders/all`
3. **Retrieve Order by ID** — `GET /api/orders/{id}`

> ⚠️ The **Order ID must be provided manually** by the client and must not be null or auto-generated.

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Programming Language |
| Spring Boot | 3.2.0 | Application Framework |
| Spring Data JPA | 3.2.0 | ORM / Database Abstraction |
| Hibernate | 6.x | JPA Implementation |
| MySQL | 8.x | Relational Database |
| Maven | 3.x | Build & Dependency Management |
| Postman | Latest | API Testing Tool |

---

## 📁 Project Structure

```
OrderProject/
│
├── pom.xml                                          ← Maven dependencies
├── README.md                                        ← Project documentation
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/klef/fsad/exam/
    │   │       │
    │   │       ├── ExamApplication.java             ← Main Spring Boot Entry Point
    │   │       │
    │   │       ├── model/
    │   │       │   └── Order.java                   ← JPA Entity Class
    │   │       │
    │   │       ├── repository/
    │   │       │   └── OrderRepository.java         ← Spring Data JPA Repository
    │   │       │
    │   │       ├── service/
    │   │       │   ├── OrderService.java            ← Service Interface
    │   │       │   └── OrderServiceImpl.java        ← Service Implementation
    │   │       │
    │   │       └── controller/
    │   │           └── OrderController.java         ← REST Controller
    │   │
    │   └── resources/
    │       └── application.properties              ← Database & App Configuration
    │
    └── test/
        └── java/com/klef/fsad/exam/
            └── ExamApplicationTests.java           ← Spring Context Test
```

---

## 🗂️ Entity Details

### `Order.java` — `@Entity` mapped to table `orders`

| Field | Data Type | Column | Constraint | Description |
|---|---|---|---|---|
| `orderId` | `int` | `order_id` | `@Id`, NOT NULL | **Manually provided** — no auto-generation |
| `name` | `String` | `name` | NOT NULL | Customer / Order name |
| `orderDate` | `LocalDate` | `order_date` | NOT NULL | Date of the order |
| `status` | `String` | `status` | NOT NULL | PENDING / CONFIRMED / DELIVERED / CANCELLED |
| `quantity` | `int` | `quantity` | — | Number of items |
| `totalAmount` | `double` | `total_amount` | — | Total price |
| `customerEmail` | `String` | `customer_email` | — | Customer email address |

> 📌 `orderId` uses `@Id` **without** `@GeneratedValue` — the client must always supply it.

---

## 🔗 API Endpoints

### Base URL
```
http://localhost:8080/api/orders
```

---

### 1. ➕ POST — Add a New Order

| Property | Value |
|---|---|
| **Method** | `POST` |
| **URL** | `http://localhost:8080/api/orders/add` |
| **Content-Type** | `application/json` |

**Request Body:**
```json
{
    "orderId": 101,
    "name": "John Doe",
    "orderDate": "2025-03-14",
    "status": "PENDING",
    "quantity": 3,
    "totalAmount": 1500.00,
    "customerEmail": "john.doe@example.com"
}
```

**Success Response — `201 CREATED`:**
```
Order added successfully with ID: 101
```

**Error Response — `400 BAD REQUEST` (duplicate ID):**
```
Failed: Order with ID 101 already exists in the database.
```

---

### 2. 📋 GET — Retrieve All Orders

| Property | Value |
|---|---|
| **Method** | `GET` |
| **URL** | `http://localhost:8080/api/orders/all` |

**Response — `200 OK`:**
```json
[
    {
        "orderId": 101,
        "name": "John Doe",
        "orderDate": "2025-03-14",
        "status": "PENDING",
        "quantity": 3,
        "totalAmount": 1500.0,
        "customerEmail": "john.doe@example.com"
    }
]
```

---

### 3. 🔍 GET — Retrieve Order by ID

| Property | Value |
|---|---|
| **Method** | `GET` |
| **URL** | `http://localhost:8080/api/orders/101` |

**Success Response — `200 OK`:** Returns the matching Order JSON

**Not Found Response — `404 NOT FOUND`:**
```
Order not found with ID: 101
```

---

## ⚙️ Database Configuration

**Database Name:** `fsadexam`

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fsadexam?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_password_here

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

> ✅ `createDatabaseIfNotExist=true` will **automatically create** the `fsadexam` database on first run.

> ✅ `ddl-auto=update` will **automatically create** the `orders` table based on the entity class.

---

## ▶️ How to Run

### Prerequisites
- ✅ Java 17+ installed
- ✅ MySQL Server running on port `3306`
- ✅ Maven installed (or use IntelliJ's built-in Maven)

### Steps

**Step 1 — Clone the repository:**
```bash
git clone https://github.com/YOUR_USERNAME/OrderProject.git
cd OrderProject
```

**Step 2 — Update MySQL credentials** in `src/main/resources/application.properties`

**Step 3 — Build the project:**
```bash
mvn clean install
```

**Step 4 — Run the application:**
```bash
mvn spring-boot:run
```

**Step 5 — Application is running at:**
```
http://localhost:8080
```

---

## 🧪 Testing with Postman

### Test 1 — Add Order (POST)

1. Open **Postman**
2. Set method to **POST**
3. URL: `http://localhost:8080/api/orders/add`
4. Go to **Body** → select **raw** → select **JSON**
5. Paste the request body:
```json
{
    "orderId": 201,
    "name": "Alice Smith",
    "orderDate": "2025-03-14",
    "status": "CONFIRMED",
    "quantity": 5,
    "totalAmount": 2500.00,
    "customerEmail": "alice@example.com"
}
```
6. Click **Send**
7. Expected: `201 Created` — `Order added successfully with ID: 201`

---

### Test 2 — Get All Orders (GET)

1. Set method to **GET**
2. URL: `http://localhost:8080/api/orders/all`
3. Click **Send**
4. Expected: `200 OK` — JSON array of all orders

---

### Test 3 — Get Order by ID (GET)

1. Set method to **GET**
2. URL: `http://localhost:8080/api/orders/201`
3. Click **Send**
4. Expected: `200 OK` — JSON of the matching order

---

## 📐 Layer Architecture

```
Client (Postman)
      │
      ▼
 Controller Layer   →  OrderController.java       (@RestController)
      │
      ▼
 Service Layer      →  OrderService.java          (Interface)
                    →  OrderServiceImpl.java       (@Service)
      │
      ▼
 Repository Layer   →  OrderRepository.java       (@Repository, JpaRepository)
      │
      ▼
 Database           →  MySQL : fsadexam : orders table
```

---

## 👨‍💻 Author

| Field | Details |
|---|---|
| **University** | KL University (KLEF) |
| **Department** | Computer Science & Engineering |
| **Course** | Full Stack Application Development (FSAD) |
| **Assignment** | Spring Boot JPA — Order Management System |
| **Package** | `com.klef.fsad.exam` |
| **Database** | `fsadexam` |

---

*© KL University — FSAD Lab Assignment | Order Management System using Spring Boot & JPA*
