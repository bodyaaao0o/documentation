# PayPal MVC Project — Laboratory Work №3

## Project Description

This project was developed for Laboratory Work №3 using the MVC architectural pattern.

The system models a simplified PayPal payment platform.  
The main domain entity is **Transaction**.

The application allows users to:

- view transactions
- add new transactions
- edit existing transactions
- delete transactions

This project is based on Laboratory Work №2, where layered architecture and business logic were implemented.

---

## Technologies Used

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- PostgreSQL
- Thymeleaf
- Bootstrap 5
- Maven

---

## Architecture

The project follows the MVC pattern:

- **Model** → Transaction entity + database interaction
- **View** → HTML pages using Thymeleaf
- **Controller** → request handling

Additional layered architecture:

- Controller
- Service (interface)
- Service Implementation
- Repository
- Database

---

## Main Entity

### Transaction

Fields:

- id
- amount
- currency
- status

---

## Functional Features

Implemented CRUD operations:

### Create

Add a new transaction.

### Read

Display all transactions.

### Update

Edit existing transaction.

### Delete

Remove transaction from database.

---

## Database Configuration

Database used: PostgreSQL

Example `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/lab2
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8085
```
