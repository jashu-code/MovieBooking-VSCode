# Movie Ticket Booking System (starter)

This VS Code-ready project contains a Spring Boot + MySQL backend and a simple registration page.

## Requirements
- JDK 21
- MySQL Server
- VS Code with the Extension Pack for Java (and optionally Spring Boot Extension Pack)
- Maven (or use the included Maven wrapper if you add one)

## 1. Create the database
Open MySQL Workbench and run:

```sql
CREATE DATABASE movie_booking;
```

## 2. Configure the database
Open `src/main/resources/application.properties` and replace `CHANGE_ME` with your MySQL password.

## 3. Open in VS Code
Extract the ZIP, then in VS Code choose **File → Open Folder** and select `MovieBooking`.

## 4. Run the application
From the VS Code terminal, run:

```bash
mvn spring-boot:run
```

Or open `MovieBookingApplication.java` and click **Run** above `main`.

## 5. Open the registration page
Visit http://localhost:8080/

## 6. Test the API directly (optional)
POST `http://localhost:8080/api/users/register`

Body (JSON):

```json
{
  "name": "Rahul",
  "email": "rahul@example.com",
  "password": "Rahul@123",
  "phone": "9876543210"
}
```

Expected: HTTP 201 Created. The password is BCrypt-hashed before saving.

## Current scope
This is the first runnable foundation: user registration and a basic registration page.
Movie, theatre, showtime, seat locking, booking, payment, ticket/QR and admin modules are planned next. Payment integration is not included yet.

## Important
Do not use `spring.jpa.hibernate.ddl-auto=update` as a production migration strategy. Use database migrations and environment variables for production credentials.
