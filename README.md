# Insurance Claim Management System

A comprehensive Spring Boot application for managing insurance policies, claims, and policy holders with JWT authentication and role-based access control.



## Tech Stack

* **Backend**: Spring Boot 3.5.5
* **Security**: Spring Security with JWT
* **Database**: MySQL 8.0
* **ORM**: Spring Data JPA / Hibernate
* **Documentation**: Swagger/OpenAPI 3
* **Testing**: JUnit 5, Mockito
* **Build Tool**: Maven
* **Java Version**: 17

## Prerequisites

* Java 17 or higher
* MySQL 8.0 or higher
* Maven 3.9.7 or higher
* Postman (for API testing)

## Installation & Setup



### 1. Database Setup

-- Create database
CREATE DATABASE insurance_db;

OR

-- Run the schema.sql file provided in the MySQL workbench


### 2. Configure Database

Update src/main/resources/application.properties:

properties

* spring.datasource.url=jdbc:mysql://localhost:3306/insurance\_db
* spring.datasource.username=your\_username
* spring.datasource.password=your\_password

### 3\. Build the Project

mvn clean install

### 4\. Run the Application

mvn spring-boot:run

The application will start on http://localhost:8080

## API Documentation

### Swagger UI

**Swagger UI**: http://localhost:8080/swagger-ui.html

### Authentication

Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbkBpbnN1cmFuY2UuY29tIiwicm9sZSI6IkFETUlOIiwiaWF0IjoxNjk5MzQ0MDAwLCJleHAiOjE2OTk0MzA0MDB9

## API Endpoints

### Authentication APIs

POST /api/auth/register : Open
POST /api/auth/login : Open

### Policy Holder APIs

POST /api/policyholders  : ADMIN
GET  /api/policyholders/{id} : ADMIN

### Policy APIs

POST  /api/policies - ADMIN
GET  /api/policies/{id} - ADMIN/AGENT

### Claim APIs

POST /api/claims : AGENT
POST /api/claims/upload : Upload Claim Document : AGENT
GET  /api/claims/{id} : Get Claim Details : ADMIN/AGENT
GET  /api/claims/all : Get All Claims : ADMIN



## Testing

### Run Unit Tests

mvn test



## Configuration

### Key Configuration Properties

# File Upload

spring.servlet.multipart.max-file-size=10MB
file.upload.dir=./uploads/

# Swagger

springdoc.swagger-ui.path=/swagger-ui.html
springdoc.api-docs.path=/api-docs
springdoc.api-docs.enabled=true

\#logging
logging.level.com.axieva.InsuranceClaim = DEBUG

# MySQL Driver and URL

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/insurance\_db?useSSL=false\&serverTimezone=UTC

# Replace with your MySQL username and password

spring.datasource.username=root
spring.datasource.password=password

# MySQL Dialect

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Show SQL queries (optional)

spring.jpa.show-sql=true





### Logs

Check application logs for detailed error information:
application.log and Console

## Database Schema

The application uses 4 main tables:

* users - Authentication and user roles
* policy_holders - Policy holder information
* policies - Insurance policy details
* claims - Insurance claims with status tracking
