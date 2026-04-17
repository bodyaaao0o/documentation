# Laboratory Work 2 – Backend Application

This project was developed as part of **Laboratory Work №2** for the course *Software Documentation and Design Patterns*.

## Description

The application implements a backend system with a **three-layer architecture**:

- Presentation layer (Controller)
- Business logic layer (Service)
- Data access layer (Repository)

The system reads transaction data from a **CSV file**, processes it, and stores it in a **PostgreSQL database** using **Hibernate ORM**.

REST API endpoints allow importing data from the CSV file and retrieving stored transactions.

## Technologies

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Swagger (OpenAPI)

## Project Structure


src/main/java/com/example/lab2
│
├ controller
├ service
├ repository
├ model
└ util


## API Endpoints

Import CSV data:


POST /transactions/import


Get all transactions:


GET /transactions


## Running the Application

1. Configure database connection in `application.properties`
2. Generate CSV file using `CsvGenerator`
3. Run the application:


mvn spring-boot:run