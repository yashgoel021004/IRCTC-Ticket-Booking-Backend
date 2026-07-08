# 🚆 IRCTC Ticket Booking Backend

A console-based **IRCTC Ticket Booking System** built using **Java 21** and **Gradle**. This project simulates the core functionalities of an online railway reservation system, including user authentication, train search, seat booking, and ticket management.

## ✨ Features

- User Registration (Sign Up)
- User Login with BCrypt Password Hashing
- Search Available Trains
- View Train Routes & Timings
- Seat Booking
- Fetch Booking Details
- Cancel Booking
- JSON-based Data Persistence using Jackson
- Interactive Command Line Interface (CLI)

---

## 🛠 Tech Stack

- Java 21
- Gradle
- Jackson Databind
- jBCrypt
- IntelliJ IDEA

---

## 📂 Project Structure

```
IRCTC-Ticket-Booking/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── org/example/
│   │   │   │       ├── entities/
│   │   │   │       ├── Services/
│   │   │   │       ├── util/
│   │   │   │       ├── LocalDb/
│   │   │   │       └── App.java
│   │   │   └── resources/
│   │   └── test/
│   └── build.gradle
│
├── gradle/
├── gradlew
├── gradlew.bat
└── settings.gradle
```

---

## ⚙️ Current Functionalities

- User Authentication
  - Sign Up
  - Login

- Train Management
  - Search trains between two stations
  - Display route and timings
  - View available seats

- Ticket Management
  - Book a seat
  - Fetch booked tickets
  - Cancel booking

- Data Storage
  - Users stored in JSON
  - Trains stored in JSON
  - Passwords stored as BCrypt hashes

---

## ▶️ Running the Project

### Clone the Repository

```bash
git clone https://github.com/<your-username>/IRCTC-Ticket-Booking-Backend.git
```

### Navigate to the Project

```bash
cd IRCTC-Ticket-Booking-Backend
```

### Run using Gradle

```bash
./gradlew run
```

Or simply run `App.java` from IntelliJ IDEA.

---

## 📸 Sample Menu

```
...Running Train Booking System...

1. Sign Up
2. Log In
3. Fetch Booking
4. Search Trains
5. Book a Seat
6. Cancel Booking
7. Exit
```

---

## 🚀 Future Enhancements

- Logout
- Booking History
- User Profile
- PNR Generation
- Waiting List / RAC
- Fare Calculation
- Admin Panel
- MySQL Database Integration
- JDBC Repository Layer
- Spring Boot REST APIs
- JWT Authentication
- React Frontend

---

## 📚 Learning Objectives

This project demonstrates:

- Object-Oriented Programming (OOP)
- File Handling
- JSON Serialization & Deserialization
- Password Hashing using BCrypt
- Service Layer Design
- Collections Framework
- Java Streams & Optional
- Gradle Project Management

---

## 👨‍💻 Author

**Yash Goel**

If you found this project useful, feel free to ⭐ the repository.
