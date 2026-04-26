# 🚀 Spring Boot + JDBC + H2 Demo

This project demonstrates a simple **Spring Boot application** using **JDBC (JdbcTemplate)** with an **H2 in-memory database**.
It follows a clean **layered architecture** to perform basic database operations.

---

## 📌 Tech Stack

* Java
* Spring Boot
* Spring JDBC (JdbcTemplate)
* H2 Database (In-Memory)

---

## 📌 Features

* Insert data into database
* Fetch all records
* Clean layered architecture
* Uses RowMapper for object mapping
* Demonstrates Dependency Injection (DI)

---

## 📌 Project Structure

```
com.example.project
│
├── model        → Entity/POJO classes
├── dao          → Database access layer (Repository)
├── service      → Business logic layer
└── main         → Application entry point
```

---

## 📌 How It Works

1. Application starts using Spring Boot
2. Beans are created by Spring Container
3. Main class calls Service layer
4. Service calls Repository layer
5. Repository uses JdbcTemplate to execute SQL
6. Data is stored/retrieved from H2 Database
7. Result is returned and printed

---

## 📌 Database (H2)

* In-memory database (no setup required)
* Runs automatically with the application

### Example Table:

```
student (
  name VARCHAR,
  rollNo INT PRIMARY KEY,
  marks INT
)
```

---

## 📌 Key Concepts

* **JdbcTemplate** → Simplifies JDBC operations
* **RowMapper** → Converts DB rows into Java objects
* **Dependency Injection** → Spring injects required objects
* **IoC Container** → Manages all beans
* **Layered Architecture** → Separation of concerns

---

## 📌 How to Run

1. Clone the repository
2. Open in IDE (IntelliJ / Eclipse)
3. Run the main class
4. Output will be displayed in console

---

## 📌 Learning Outcome

* Understanding of Spring Boot basics
* Working with JdbcTemplate
* Structuring backend applications
* Connecting Java application with database

---

## 📌 Future Improvements

* Add UPDATE & DELETE operations
* Add REST APIs (Spring Web)
* Connect with MySQL/PostgreSQL
* Add validation

---

## 📌 Author

Jayesh Gehlot

---

## ⭐ If you like this project, give it a star!
