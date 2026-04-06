# Hospital Management System (Spring Boot + JWT)

## Overview

This is a **Hospital Management System REST API** built using **Spring Boot**.
It provides secure access to patient data using **JWT Authentication** and supports full **CRUD operations**.

---

## Features

* User Authentication (Register & Login)
* JWT Token-based Security
* Role-based structure (ADMIN)
* Patient Management (CRUD APIs)
* H2 Database (In-memory)
* RESTful APIs
* Tested using Postman

---

## Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Security**
* **Spring Data JPA**
* **H2 Database**
* **JWT (JSON Web Token)**
* **Lombok**
* **Postman**

---

## 📂 Project Structure

```
com.bridgelabz.hospitalmanagement
│
├── config
│   ├── SecurityConfig
│   └── JwtAuthenticationFilter
│
├── controller
│   ├── AuthController
│   └── PatientController
│
├── dto
│   ├── AuthRequest
│   ├── AuthResponse
│   └── PatientDto
│
├── entity
│   ├── User
│   ├── Role
│   └── Patient
│
├── repository
│   ├── UserRepository
│   └── PatientRepository
│
├── service
│   ├── AuthService
│   ├── JwtService
│   └── PatientService
│
└── HospitalManagementApplication
```

---

## Authentication Flow

1. User registers via `/api/auth/register`
2. User logs in via `/api/auth/login`
3. JWT token is generated
4. Token is sent in header:

   ```
   Authorization: Bearer <token>
   ```
5. Protected APIs validate token using `JwtAuthenticationFilter`

---

## API Endpoints

### 🔑 Auth APIs

| Method | Endpoint           | Description       |
| ------ | ------------------ | ----------------- |
| POST   | /api/auth/register | Register user     |
| POST   | /api/auth/login    | Login & get token |

---

### Patient APIs (Protected)

| Method | Endpoint           | Description       |
| ------ | ------------------ | ----------------- |
| POST   | /api/patients      | Create patient    |
| GET    | /api/patients      | Get all patients  |
| GET    | /api/patients/{id} | Get patient by ID |
| PUT    | /api/patients/{id} | Update patient    |
| DELETE | /api/patients/{id} | Delete patient    |

---

## Testing (Postman)

### 🔹 Step 1: Login

```
POST /api/auth/login
```

```json
{
  "email": "admin@gmail.com",
  "password": "123"
}
```

Response:

```json
{
  "token": "your_jwt_token",
  "message": "Login successful"
}
```

---

### 🔹 Step 2: Access Protected API

Add Header:

```
Authorization: Bearer your_jwt_token
```

---

## ⚙️ How to Run

```bash
# Clone repo
git clone https://github.com/DEEKSHA2005/Hospital-Management-App

# Navigate
cd hospital-management-system

# Run
mvn spring-boot:run
```

---


