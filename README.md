# Student Bio Data Management System

A command-line application built with **Java** and **JDBC** for managing student bio data records using **PostgreSQL** as the database.

## Features

- **Add Student** – Register a new student with complete bio data
- **View All Students** – Display all student records in a formatted table
- **Search Student** – Fuzzy search by name, email, roll number, department, or course
- **Update Student** – Edit any field of an existing student record
- **Delete Student** – Remove a student record with confirmation prompt

## Tech Stack

- Java 17+
- JDBC (Java Database Connectivity)
- PostgreSQL
- Shell Scripts (build & run)

## Project Structure

```
student-biodata-system/
├── src/
│   └── main/
│       ├── java/com/student/
│       │   ├── App.java                  -- Main class (CLI menu)
│       │   ├── config/
│       │   │   └── DatabaseConfig.java   -- JDBC connection manager
│       │   ├── model/
│       │   │   └── Student.java          -- Student entity
│       │   ├── dao/
│       │   │   └── StudentDAO.java       -- Data access layer (CRUD)
│       │   ├── service/
│       │   │   └── StudentService.java   -- Business logic & validation
│       │   └── util/
│       │       └── ConsoleUtil.java      -- Console formatting helpers
│       └── resources/
│           ├── db.properties             -- Database connection config
│           └── db/
│               └── schema.sql            -- Table creation script
├── lib/                                  -- PostgreSQL JDBC driver
├── compile.sh                            -- Build script
├── run.sh                                -- Run script
└── README.md
```

## Student Fields

| Field           | Type         | Required |
|-----------------|--------------|----------|
| Roll Number     | VARCHAR(20)  | Yes      |
| First Name      | VARCHAR(50)  | Yes      |
| Last Name       | VARCHAR(50)  | Yes      |
| Father's Name   | VARCHAR(100) | No       |
| Mother's Name   | VARCHAR(100) | No       |
| Email           | VARCHAR(100) | Yes      |
| Phone           | VARCHAR(15)  | No       |
| Date of Birth   | DATE         | No       |
| Gender          | VARCHAR(10)  | No       |
| Blood Group     | VARCHAR(5)   | No       |
| Address         | TEXT         | No       |
| Department      | VARCHAR(100) | No       |
| Course          | VARCHAR(100) | No       |
| Enrollment Year | INT          | No       |

## Prerequisites

- Java 17 or higher
- PostgreSQL installed and running

## Setup & Installation

**1. Clone the repository**

```bash
git clone https://github.com/your-username/student-biodata-system.git
cd student-biodata-system
```

**2. Create the database**

```sql
CREATE DATABASE student_db;
```

**3. Configure database connection**

Edit `src/main/resources/db.properties` with your PostgreSQL credentials:

```properties
db.url=jdbc:postgresql://localhost:5432/student_db
db.username=your_username
db.password=your_password
```

**4. Build the project**

```bash
chmod +x compile.sh run.sh
./compile.sh
```

The build script will automatically download the PostgreSQL JDBC driver if it is not present in the `lib/` directory.

**5. Run the application**

```bash
./run.sh
```

## Usage

```
===== Student Bio Data System =====

  1.  Add Student
  2.  View All Students
  3.  Search Student
  4.  Update Student
  5.  Delete Student
  6.  Exit

  Enter choice:
```

## Architecture

The project follows a **layered architecture** pattern:

- **Model** – `Student.java` represents the student entity
- **DAO** – `StudentDAO.java` handles all database operations using `PreparedStatement`
- **Service** – `StudentService.java` contains business logic and input validation
- **Config** – `DatabaseConfig.java` manages JDBC connections via a properties file
- **Util** – `ConsoleUtil.java` provides formatted console output

## License

This project is open source and available under the [MIT License](LICENSE).
