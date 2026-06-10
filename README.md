# Library Management System

## Overview

The Library Management System is a Java-based console application designed to manage library operations efficiently. It allows librarians to add, search, issue, return, update, and delete books while maintaining records using object-oriented programming concepts and file handling techniques.

## Features

* Add new books to the library
* View all available books
* Search books by Book ID
* Update book information
* Delete books from the library
* Issue books to users
* Return issued books
* Data persistence using Serialization
* Exception handling for invalid operations
* Menu-driven console interface

## Technologies Used

* Java
* OOP Concepts
* Collections Framework (ArrayList)
* File Handling
* Serialization
* Exception Handling

## Project Structure

```text
LibraryManagementSystem
│
├── model
│   └── Book.java
│
├── service
│   ├── LibraryService.java
│   └── SerializationService.java
│
├── exception
│   └── BookNotFoundException.java
│
└── main
    └── LibraryManagementSystem.java
```

## Book Details

Each book contains:

* Book ID
* Book Title
* Author Name
* Price
* Availability Status

## Sample Menu

```text
===== LIBRARY MANAGEMENT SYSTEM =====

1. Add Book
2. View All Books
3. Search Book
4. Update Book
5. Delete Book
6. Issue Book
7. Return Book
8. Save Books
9. Exit

Enter Your Choice:
```

## OOP Concepts Implemented

### Encapsulation

Book details are stored as private fields and accessed through getter and setter methods.

### Abstraction

Library operations are separated into service classes.

### Inheritance

Custom exceptions extend Java's Exception class.

### Polymorphism

Method overriding can be extended for future enhancements.

## Exception Handling

Custom exception:

```java
BookNotFoundException
```

Thrown when a book with the specified ID is not found.

## Serialization

The project uses Java Serialization to store book records permanently.

```java
ObjectOutputStream
ObjectInputStream
```

Books are saved into a file and reloaded whenever required.

## Learning Outcomes

* Object-Oriented Programming
* Collections Framework
* File Handling
* Serialization and Deserialization
* Exception Handling
* Menu-Driven Application Development

## Future Enhancements

* GUI using Java Swing or JavaFX
* Database Integration (MySQL)
* User Authentication
* Book Category Management
* Fine Calculation System
* Online Library Portal

## Author

**Devarapalli Sreya**

* B.Tech (Computer Science)
* Java Full Stack Developer
* Passionate about Software Development and Problem Solving

## License

This project is developed for educational and learning purposes.

