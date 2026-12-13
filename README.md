# 🎟️ Eventify – Backend

Eventify is the backend REST API for the Event Ticket Booking System. It is developed using Java and Spring Boot and uses MySQL for persistent data storage.

## 🚀 Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL
- Maven
- JUnit 5
- Mockito

## ✨ Features

- User registration and login.
- Secure password encryption using BCrypt.
- JWT-based authentication.
- Role-based authorization for customers and administrators.
- Create, update, delete, and retrieve events.
- Search events by name.
- Book event tickets.
- View user bookings.
- Cancel bookings.
- Automatic seat availability management.
- Input validation and exception handling.

## 🏗️ Project Structure

```text
com.eventbooking
├── config
├── controller
├── dto
├── entity
├── enums
├── exception
├── repository
└── service
```

## ⚙️ Backend Setup

### Prerequisites

- Java 17
- Maven
- MySQL Server 8.4 or compatible version

### 1. Clone the repository

```bash
git clone https://github.com/shrutisahu477/Eventify-Backend.git
```

### 2. Open the project

```bash
cd Eventify-Backend
```

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE event_ticket_booking;
```

### 4. Configure application properties

Create `src/main/resources/application.properties` using the provided `application-example.properties` as a template.

Configure your own:
- MySQL username
- MySQL password
- JWT secret (Base64 encoded)

**Important:** Never commit real database credentials or JWT secrets.

### 5. Run the application

Using Maven Wrapper on# 🎟️ Eventify – Backend

Eventify is the backend REST API for the Event Ticket Booking System. It is developed using Java and Spring Boot and uses MySQL for persistent data storage.

## 🚀 Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL
- Maven
- JUnit 5
- Mockito

## ✨ Features

- User registration and login.
- Secure password encryption using BCrypt.
- JWT-based authentication.
- Role-based authorization for customers and administrators.
- Create, update, delete, and retrieve events.
- Search events by name.
- Book event tickets.
- View user bookings.
- Cancel bookings.
- Automatic seat availability management.
- Input validation and exception handling.

## 🏗️ Project Structure

```text
com.eventbooking
├── config
├── controller
├── dto
├── entity
├── enums
├── exception
├── repository
└── service
```

## ⚙️ Backend Setup

### Prerequisites

- Java 17
- Maven
- MySQL Server 8.4 or compatible version

### 1. Clone the repository

```bash
git clone https://github.com/shrutisahu477/Eventify-Backend.git
```

### 2. Open the project

```bash
cd Eventify-Backend
```

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE event_ticket_booking;
```

### 4. Configure application properties

Create `src/main/resources/application.properties` using the provided `application-example.properties` as a template.

Configure your own:
- MySQL username
- MySQL password
- JWT secret (Base64 encoded)

**Important:** Never commit real database credentials or JWT secrets.

### 5. Run the application

Using Maven Wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend starts at:

`http://localhost:8080`

## 🔗 API Base URL

`http://localhost:8080/api`

## 🧪 Testing

The project includes automated tests using JUnit 5 and Mockito.

**Latest recorded test result:** 23 tests passed.

Run tests using:

```powershell
.\mvnw.cmd test
```

## 🔐 Security

- Passwords are stored using BCrypt hashing.
- JWT tokens are used for authentication.
- Admin-only operations are protected using role-based authorization.
- Validation and exception handling are implemented.

## 🤖 My AI Usage

AI tools were used as a development assistant during the project.

AI assistance included:
- Understanding requirements and designing the backend structure.
- Guidance with Spring Boot, REST APIs, and JWT authentication.
- Debugging and resolving implementation errors.
- Guidance with testing and Git/GitHub.
- Preparing technical documentation.

AI-assisted contributions are acknowledged in relevant Git commit messages. The implementation was reviewed and manually tested during development.

## 👩‍💻 Developer

**Shruti Sahu**

Project: Eventify – Event Ticket Booking System