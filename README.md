# Custom DBMS in Java

A simple, command-line-based Database Management System (DBMS) written in pure Java. This project demonstrates core database functionalities like Create, Read, Update, and Delete (CRUD) using an in-memory `LinkedList` to store records. It also features a robust serialization-based backup and restore system.

---

## Features

- **Core CRUD Operations**:
  - `INSERT`: Add new employee records to the database.
  - `SELECT`: Retrieve and display all records, or search for specific records by ID or Name.
  - `UPDATE`: Modify the address and salary of an existing employee record.
  - `DELETE`: Remove an employee record from the database by their ID.

- **Advanced Querying**:
  - `COUNT`: Get the total number of employee records.
  - `MAX(Salary)`: Find and display the employee with the highest salary.
  - `Range Search`: Select employees whose salary falls within a specified minimum and maximum range.

- **Data Persistence**:
  - **Backup**: Save the entire database state (all records) to a `CustomDBMS.ser` file.
  - **Restore**: Automatically load the database from the `.ser` file on startup, preserving data between sessions.
  - **Auto-Backup**: The database is automatically saved when the application is terminated gracefully.

- **Robust ID Management**:
  - Features a custom mechanism to synchronize the auto-incrementing `EmployeeID` counter after restoring from a backup, preventing duplicate IDs.

---

## Getting Started

### Prerequisites

- **Java Development Kit (JDK)**: Version 8 or higher. You can check if you have it installed by running:
  ```sh
  java -version

javac program847.java

java program847

