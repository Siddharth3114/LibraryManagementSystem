# Library Management System

A simple desktop-based Library Management System built using Java, Swing for the GUI, and MySQL for persistent data storage. This application was developed as part of an internship project to demonstrate CRUD operations, database integration, and user-friendly interface design.

---

## Features

- Add, view, update, and delete books
- Add and list library users (with roles)
- Track inventory: total and available copies
- Borrow and return books
- View all borrow records with status
- Simple and clean user interface using Java Swing

---

## Tech Stack

- Java 20
- Java Swing (GUI)
- MySQL 8.0.x
- JDBC (MySQL Connector/J 8.3.0)
- IntelliJ IDEA

---

## Project Structure

- /LibraryManagementSystem
- - /src
- - - /model //Models for Book, User, BorrowRecord
- - - /dao //Data Access Objects
- - - /service //Business Logic Layer
- - - /ui //Swing GUI Forms
- - - DBConnection.java //JDBC connection utility
- - - Main.java //Entry Point
- - /sql
- - - create_tables.sql //DB schema script
- README.md

---

## Setup Instructions

1. Ensure Java JDK 20 and MySQL 8 are installed.
2. Clone this repository and open it in IntelliJ IDEA.
3. Run the SQL script from `/sql/create_tables.sql` to create the required tables.
4. Configure your MySQL username/password in `DBConnection.java`:

   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/librarydb";
   private static final String USER = "your_username";
   private static final String PASSWORD = "your_password";

5. Build and run Main.java to launch the application.

---

## Author

This project was created by Siddharth Singh as part of an internship assignment.
Feel free to contribute or fork the project if you find it useful!

---

## License

This project is open-source and free to use for educational purposes
