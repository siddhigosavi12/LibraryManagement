
# Library Management System

A desktop-based Library Management System developed using Java Swing and MySQL. This application helps librarians efficiently manage books, students, book issuing, and book returns through a user-friendly graphical interface.

## Application Preview

<<<<<<< HEAD
<img src="./screenshots/homepage.png" alt="Library Management System Home Page" width="800"/>
=======
![Library Management System Home Page](screenshots/homepage.png)
>>>>>>> 54fedb9a9c92919de5558f8bfd49d0fcb7580824

## Features

- Add new books
- Update book details
- Delete books
- View available books
- Add and manage student records
- Update and delete student records
- Issue books to students
- Return issued books
- View issued book records

## Technologies Used

- Java
- Java Swing (GUI)
- MySQL
- JDBC (Java Database Connectivity)
- Apache NetBeans IDE

## Database Configuration

The application uses a MySQL database named `library`.

To configure the database:

1. Install and start MySQL.
2. Create a database named `library`.
3. Configure the required tables according to the application's SQL queries.
4. Set your MySQL password as a Windows environment variable named `LIBRARY_DB_PASSWORD`.
5. Ensure that MySQL Connector/J is added to the project classpath.

The database connection uses an environment variable to keep the password out of the source code.

## How to Run

1. Clone or download this repository.
2. Open the project in Apache NetBeans.
3. Configure the MySQL database.
4. Add the MySQL Connector/J library.
5. Set the `LIBRARY_DB_PASSWORD` environment variable.
6. Build and run the project.

## Project Structure

```text
LibraryManagement/
├── src/
│   └── librarymanagement/
├── nbproject/
├── build.xml
├── manifest.mf
├── .gitignore
└── README.md
```

## Author

Developed as a Java-based Library Management System project.

