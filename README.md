Library Management System 

Project Overview:

This is a Console-Based Library Management System developed using Java and Object-Oriented Programming (OOP) concepts.

The application allows users to manage books in a library through a menu-driven console interface. Users can add books, view available books, search for books by ID, issue books, and return issued books.

-----------------------------------------------------------------

Features:

Add a new book
View all books
Search a book by ID
Issue a book
Return a book
Display issued books
Remove a book
Menu-driven console interface

-----------------------------------------------------------------

Technologies Used:

Java
OOP Concepts
ArrayList Collection Framework
Scanner Class

-----------------------------------------------------------------

OOP Concepts Implemented:

1. Encapsulation

Book attributes are declared as private and accessed using getter and setter methods.

private int bookId;
private String title;
private String author;
private boolean isIssued;

-----------------------------------------------------------------

2. Classes and Objects

Classes:

Book
Library
Main

Objects:

Book b1 = new Book(...);
Library library = new Library();

-----------------------------------------------------------------

3. Constructors

Constructors are used to initialize book objects.

public Book(int bookId, String title, String author)

-----------------------------------------------------------------

4. Aggregation

A Library contains multiple Book objects.

private ArrayList<Book> books;

Relationship:

Library HAS-A Books

Books can exist independently of the Library, therefore this relationship represents Aggregation.

-----------------------------------------------------------------

5. Code Reusability

The issueBook() and returnBook() methods reuse the searchBookById() method instead of duplicating search logic.

Book book = searchBookById(bookId);
Project Structure
LibraryManagementSystem/
│
├── Book.java
├── Library.java
└── Main.java
Class Description
Book.java

Represents a book in the library.

Attributes:

bookId
title
author
isIssued

Methods:

getBookId()
getTitle()
getAuthor()
isIssued()
setIssued()
Library.java

Manages all library operations.

Methods:

addBook(Book book)
removeBook(int bookId)
searchBookById(int bookId)
displayBooks()
issueBook(int bookId)
returnBook(int bookId)
displayIssuedBooks()
Main.java

Entry point of the application.

Responsibilities:

Display menu
Accept user input
Call library operations
Sample Output
===== LIBRARY MANAGEMENT SYSTEM =====

1. Add Book
2. View Books
3. Search Book
4. Issue Book
5. Return Book
6. Exit

Enter Choice: 1

Enter Book ID: 101
Enter Title: Java Programming
Enter Author: James Gosling

Book Added Successfully
How to Run
Compile
javac *.java
Run
java Main
Learning Outcomes

Through this project, the following concepts were practiced:

Java Fundamentals
Classes and Objects
Constructors
Encapsulation
Aggregation
Collections (ArrayList)
Scanner Class
Method Reusability
Menu-Driven Programming
Object-Oriented Design

-----------------------------------------------------------------

Future Enhancements:

Student Management
Librarian Management
Abstract Classes
Interfaces
Runtime Polymorphism
File Handling
Database Integration (MySQL)
User Authentication
GUI using JavaFX or Swing

-----------------------------------------------------------------

Author:

Iswarya M
