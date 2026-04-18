# Hospital Management System (Spring Boot + JWT)

## Overview
This project is a mini Hospital Management System backend built using Spring Boot.  
It focuses on implementing JWT-based authentication, securing APIs, and performing CRUD operations using a clean layered architecture.

This project is intentionally simple and designed for learning and demonstration purposes.

---

## Project Goals
- Understand Spring Boot project structure
- Implement JWT authentication
- Secure REST APIs
- Perform CRUD operations
- Follow a clean layered architecture

---

## Modules

### Auth Module
Handles authentication and security:
- User registration
- User login
- JWT token generation
- JWT token validation
- Securing APIs

### Patient Module
Handles patient management:
- Add patient
- View all patients
- View patient by ID
- Update patient details
- Delete patient

---

## Architecture

The project follows a layered architecture:

Controller → Service → Repository → Database  
                        ↑  
                   Security Layer (JWT Filter)

### Layers
- Controller: Handles HTTP requests and responses
- Service: Contains business logic
- Repository: Handles database operations
- Entity: Represents database tables
- DTO: Used for request and response data transfer
- Config: Handles security and JWT configuration

---

## Security (JWT)

- JWT is used for authentication instead of session-based authentication
- Token is generated during login
- Token must be sent with every secured request
- APIs are protected using a custom JWT filter

### Flow
Login → Generate Token → Client stores token → Client sends token → Filter validates → Access granted

---

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Security
- JWT (JJWT)
- Spring Data JPA
- MySQL
- Lombok
- Maven

---

## Database Design

### Users Table
- id
- name
- email
- password
- role

### Patients Table
- id
- name
- age
- gender
- disease
- address
- phoneNumber

---

## API Endpoints

### Auth APIs

Register  
POST /api/auth/register  

Login  
POST /api/auth/login  

---

### Patient APIs (Secured)

Add Patient  
POST /api/patients  

Get All Patients  
GET /api/patients  

Get Patient by ID  
GET /api/patients/{id}  

Update Patient  
PUT /api/patients/{id}  

Delete Patient  
DELETE /api/patients/{id}  

---

## Authorization Header

Authorization: Bearer <your_jwt_token>

---

## Setup Instructions

1. Clone the repository
2. Configure MySQL in application.properties
3. Create database:
   CREATE DATABASE hospital_db;
4. Run the application
5. Use Postman or any API client to test APIs

---

## Testing Flow

1. Register a user
2. Login to get JWT token
3. Copy the token
4. Use the token in Authorization header
5. Access patient APIs

---

## Features

- JWT-based authentication
- Secure REST APIs
- Clean layered architecture
- CRUD operations
- Password encryption using BCrypt

---

## Limitations

- No frontend
- No doctor module
- No appointment system
- Basic role handling
- No OAuth integration

---

## Future Enhancements

- Add doctor module
- Add appointment system
- Implement role-based authorization
- Add Google OAuth login
- Build frontend using React or Angular
- Add pagination and filtering
- Add Swagger documentation

---

## Key Learning Outcomes

- Understanding Spring Boot architecture
- Implementing JWT authentication
- Securing APIs using filters
- Using JPA for database operations
- Building a structured backend system

---

## Summary

A backend application demonstrating JWT-based authentication and secured CRUD operations using Spring Boot and MySQL.
