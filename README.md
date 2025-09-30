# Airline Complaint Management System (Backend)

## Overview
A Spring Boot backend for managing airline complaints with CRUD operations.

## Endpoints
- POST /complaints: Create a complaint
- GET /complaints: List all complaints
- GET /complaints/{id}: View a complaint by ID
- PUT /complaints/{id}: Update a complaint
- DELETE /complaints/{id}: Delete (cancel) a complaint

## Setup
1. Ensure Java 17+ and Maven are installed.
2. Run `mvn clean install`.
3. Run `mvn spring-boot:run`.
4. Test with Postman or curl (base URL: http://localhost:8080).
5. Access H2 console at http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb, username: sa, password: password).

## Dependencies
- Spring Boot 3.3.4
- Spring Data JPA
- H2 Database