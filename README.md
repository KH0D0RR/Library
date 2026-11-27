# Library Management System

A small console application written in Java for managing a library: books, members, and borrowing. Built as a university course project to practice object-oriented programming, collections, file I/O, and exception handling.

## Features

- Add and remove books
- Register members
- Check out and return books (maximum 3 books per member)
- Search books by title or author (case-insensitive)
- Data is saved to text files and loaded again on the next start

## Project structure

```
library-management-system/
├── src/
│   ├── Book.java
│   ├── Member.java
│   ├── Library.java
│   ├── LibraryException.java
│   └── Main.java
├── data/            # books.txt and members.txt are created here
├── .gitignore
└── README.md
```

## Requirements

- Java 8 or newer (JDK)

## How to compile and run

From the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

## Example session

```
===== Library Management System =====
1. Add book
...
Choose an option: 1
ISBN: 111
Title: Clean Code
Author: Robert C. Martin
Book added.

Choose an option: 5
Member ID: m1
Name: Sara
Member added.

Choose an option: 7
ISBN of the book: 111
Member ID: m1
Book checked out.

Choose an option: 3
[111] "Clean Code" by Robert C. Martin - Borrowed by m1
```

## Concepts demonstrated

- Classes, encapsulation, and constructors
- Custom checked exception (`LibraryException`)
- Collections: `LinkedHashMap`, `ArrayList`
- File I/O with `BufferedReader` and `PrintWriter` (try-with-resources)

## Possible improvements

- Due dates and late fees
- JUnit tests
- A JavaFX or Swing GUI
- A database (SQLite) instead of text files

## Author

Khodor Al Zein - Lebanese International University, CSCI300
