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

Using Maven Wrapper on