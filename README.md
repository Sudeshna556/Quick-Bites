# Quick-Bites
QuickBite 🍕 | Food Delivery Backend Application built with Spring Boot, Spring Data JPA, Hibernate, MySQL, and JWT Authentication. Implements REST APIs, CRUD operations, validation, exception handling, and layered architecture following industry best practices.

# Architecture

Controller
↓
Service
↓
Repository
↓
Hibernate/JPA
↓
MySQL Database

# Learning Outcomes
- Developed REST APIs using Spring Boot

- Implemented CRUD operations using JPA Repository

- Applied Dependency Injection and Constructor Injection

- Used Bean Validation for request validation

- Handled exceptions with proper HTTP status codes

- Integrated JWT-based authentication

- Designed scalable backend architecture

# Configuration

Set `DB_PASSWORD` to the MySQL password and `JWT_SECRET` to a Base64-encoded
32-byte signing key before starting the application. For example, generate a
key with `openssl rand -base64 32`.
