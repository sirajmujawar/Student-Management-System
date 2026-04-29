# 🎓 Student Management System

A full-stack **web-based Student Management System** built using **Java Servlets**, **JSP**, **JDBC**, and **PostgreSQL**. The application provides a secure, session-based interface to register, view, update, and delete student records through a browser.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Application Flow](#application-flow)
- [Project Structure](#project-structure)
- [Architecture](#architecture)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Configuration](#configuration)
- [How to Run](#how-to-run)
- [Servlet URL Mappings](#servlet-url-mappings)
- [Technologies Used](#technologies-used)
- [Maven Dependencies](#maven-dependencies)
- [Author](#author)

---

## 📖 Overview

This is a **web application** (packaged as a `.war` file) deployed on a **Jakarta EE servlet container** (e.g., Apache Tomcat). It allows users to:

- **Register** as a student through a web form
- **Log in** using their email and password (validated against the database)
- **View** all student records in a styled HTML table
- **Update** any student's details via an edit form
- **Delete** a student record with a single click
- **Log out** securely with session invalidation

The default landing page is `login.html`, as configured in `web.xml`.

---

## ✨ Features

| # | Feature | HTTP Method | Servlet URL |
|---|---------|-------------|-------------|
| 1 | Student Registration (add new student) | POST | `/register` |
| 2 | Student Login (email + password validation) | POST | `/validation` |
| 3 | Display all students in a table | GET | `/display` |
| 4 | Update student details | POST | `/update` |
| 5 | Delete a student by ID | GET | `/delete` |
| 6 | Logout (session invalidation) | GET | `/logout` |

---

## 🔄 Application Flow

```
Browser
  │
  ▼
login.html  ──────────POST /validation──────────►  StudentValidation.java
  │                                                      │
  │                                               (email + password check)
  │                                                      │
  ├── valid ──────────────────────────────────►  HomePage.jsp  (session set)
  │                                                      │
  │                                          ┌───────────┼────────────┐
  │                                          ▼           ▼            ▼
  │                                   /register      /display      /logout
  │                                      │               │             │
  │                              register.html    display-student.jsp  login.html
  │                              (fill form)      (table of students)
  │                                  │                   │
  │                            POST /register       Update / Delete
  │                         SaveStudentController  UpdateStudentController
  │                                                  DeleteStudent
  │
  └── invalid ─────────────────────────────────►  register.html
```

---

## 🗂️ Project Structure

```
Student-Management-System/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/qsp/Student_Management_System/
        │       ├── Connection_layer/
        │       │   └── GetConnection.java            # JDBC connection factory
        │       ├── Entity_layer/
        │       │   └── Student.java                  # Student POJO
        │       ├── Dao_layer/
        │       │   └── StudentDao.java               # All database operations
        │       └── Controller_layer/
        │           ├── StudentValidation.java         # Login servlet  (@/validation)
        │           ├── SaveStudentController.java     # Register servlet (@/register)
        │           ├── DisplayStudentRecords.java     # Display servlet  (@/display)
        │           ├── UpdateStudentController.java   # Update servlet   (@/update)
        │           ├── DeleteStudent.java             # Delete servlet   (@/delete)
        │           └── LogOutController.java          # Logout servlet   (@/logout)
        └── webapp/
            ├── login.html                            # Login page (default welcome page)
            ├── register.html                         # Student registration form
            ├── HomePage.jsp                          # Dashboard (session-protected)
            ├── display-student.jsp                   # Student records table
            ├── update-form.jsp                       # Edit student form
            └── WEB-INF/
                └── web.xml                           # Deployment descriptor
```

---

## 🏛️ Architecture

This project follows a **4-layer MVC-style architecture**:

```
┌──────────────────────────────────────────────┐
│           View Layer (JSP / HTML)            │  login.html, register.html,
│                                              │  HomePage.jsp, display-student.jsp,
│                                              │  update-form.jsp
├──────────────────────────────────────────────┤
│         Controller Layer (Servlets)          │  StudentValidation, SaveStudentController,
│                                              │  DisplayStudentRecords, UpdateStudentController,
│                                              │  DeleteStudent, LogOutController
├──────────────────────────────────────────────┤
│            DAO Layer (StudentDao)            │  saveStudent, getAllStudent,
│                                              │  getAllStudentById, deleteStudentById,
│                                              │  updateStudent, getAllStudentByEmailAndPassword
├──────────────────────────────────────────────┤
│     Connection Layer (GetConnection)         │  DriverManager → PostgreSQL JDBC Connection
└──────────────────────────────────────────────┘
```

### Layer Descriptions

| Layer | Class(es) | Responsibility |
|-------|-----------|----------------|
| **Connection Layer** | `GetConnection` | Loads `org.postgresql.Driver` and returns a `Connection` via `DriverManager.getConnection()` |
| **Entity Layer** | `Student` | POJO with fields: `sid`, `name`, `age`, `email`, `password`, `gender` and their getters/setters |
| **DAO Layer** | `StudentDao` | All SQL operations using `PreparedStatement` and `ResultSet` |
| **Controller Layer** | 6 Servlets | Handle HTTP requests/responses, read form data, call DAO, redirect/forward |
| **View Layer** | JSP + HTML files | Render UI, forms, and data tables in the browser |

---

## ✅ Prerequisites

Make sure the following are installed:

- **Java JDK 8** or higher
- **Apache Maven 3.x**
- **Apache Tomcat 10.x** (supports Jakarta EE / `jakarta.servlet` API)
- **PostgreSQL** (running locally on port `5432`)
- An IDE such as **Eclipse** or **IntelliJ IDEA** (recommended)

> ⚠️ **Tomcat Version Note:** This project uses `jakarta.servlet-api 6.0.0`. Use **Tomcat 10+** which supports the `jakarta.*` namespace. Tomcat 9 and below use the older `javax.servlet` namespace and will **not** work.

---

## 🗄️ Database Setup

### 1. Create the Database

Open **pgAdmin** or the **psql** terminal and run:

```sql
CREATE DATABASE student_management_system;
```

### 2. Connect and Create the Student Table

```sql
\c student_management_system

CREATE TABLE student (
    sid      INT PRIMARY KEY,
    name     VARCHAR(100),
    age      INT,
    email    VARCHAR(100),
    password VARCHAR(100),
    gender   VARCHAR(10)
);
```

> **Important:** The column order must match the `INSERT` statement in `StudentDao.java`:
> `INSERT INTO student VALUES (sid, name, age, email, password, gender)`

---

## ⚙️ Configuration

The database credentials are hardcoded in:

```
src/main/java/com/qsp/Student_Management_System/Connection_layer/GetConnection.java
```

Update these constants to match your PostgreSQL setup:

```java
private final static String URL      = "jdbc:postgresql://localhost:5432/student_management_system";
private final static String USER     = "postgres";
private final static String PASSWORD = "your_password_here";   // ⚠️ Replace this
```

> ⚠️ **Security Notice:** Avoid hardcoding credentials in source code for production deployments. Use environment variables, a `context.xml` JNDI datasource, or a `.properties` file instead.

---

## ▶️ How to Run

### Option 1 – Eclipse IDE (Recommended)

1. Open Eclipse → **File → Import → Existing Maven Projects**.
2. Select the `Student-Management-System` folder and click **Finish**.
3. Wait for Maven to download all dependencies.
4. Right-click the project → **Run As → Run on Server**.
5. Select your **Apache Tomcat 10.x** server instance and click **Finish**.
6. The app opens at: `http://localhost:8080/Student-Management-System/`

### Option 2 – Maven WAR Build + Manual Tomcat Deploy

```bash
# Navigate to the project directory
cd Student-Management-System

# Build the WAR file
mvn clean package

# Copy the WAR to Tomcat's webapps directory
cp target/Student-Management-System.war /path/to/tomcat/webapps/

# Start Tomcat
/path/to/tomcat/bin/startup.sh    # Linux/Mac
/path/to/tomcat/bin/startup.bat   # Windows
```

Then open: `http://localhost:8080/Student-Management-System/`

---

## 🌐 Servlet URL Mappings

| Servlet Class | URL Pattern | Method | Action |
|---------------|------------|--------|--------|
| `StudentValidation` | `/validation` | POST | Validates login credentials; creates session on success |
| `SaveStudentController` | `/register` | POST | Reads form data, saves new student to DB |
| `DisplayStudentRecords` | `/display` | GET | Fetches all students, forwards to `display-student.jsp` |
| `UpdateStudentController` | `/update` | POST | Reads updated form data, updates student record in DB |
| `DeleteStudent` | `/delete` | GET | Reads `Sid` query param, deletes student from DB |
| `LogOutController` | `/logout` | GET | Invalidates HTTP session, redirects to `login.html` |

---

## 🖥️ Pages & Views

| File | Purpose |
|------|---------|
| `login.html` | Default landing page — email + password login form |
| `register.html` | Student registration form (sid, name, age, email, password, gender) |
| `HomePage.jsp` | Session-protected dashboard with links to Add Student, View Students, Logout |
| `display-student.jsp` | Table of all student records with Update and Delete buttons per row |
| `update-form.jsp` | Pre-filled edit form for updating a student's details |

> The `HomePage.jsp` checks the session attribute `"name"`. If the session is missing or expired, it displays a **"First Login Required!"** error instead of the dashboard.

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | JDK 8+ | Core programming language |
| **Jakarta Servlet API** | `6.0.0` | HTTP request/response handling |
| **JSP (Jakarta Server Pages)** | Built-in | Dynamic HTML view rendering |
| **JDBC** | Built-in | Java Database Connectivity API |
| **PostgreSQL** | 14+ (recommended) | Relational database backend |
| **Apache Tomcat** | 10.x | Jakarta EE Servlet Container |
| **Apache Maven** | 3.x | Build tool & dependency management |
| **PostgreSQL JDBC Driver** | `42.7.8` | Connects Java to PostgreSQL |
| **JUnit** | `4.13.1` | Unit testing framework |

---

## 📦 Maven Dependencies

Declared in `pom.xml`:

```xml
<!-- Jakarta Servlet API (provided by Tomcat at runtime) -->
<dependency>
    <groupId>jakarta.servlet</groupId>
    <artifactId>jakarta.servlet-api</artifactId>
    <version>6.0.0</version>
    <scope>provided</scope>
</dependency>

<!-- PostgreSQL JDBC Driver -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.8</version>
    <scope>compile</scope>
</dependency>

<!-- JUnit for testing -->
<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.13.1</version>
    <scope>test</scope>
</dependency>
```

The project is packaged as a **WAR** file (`<packaging>war</packaging>`), with the final artifact named `Student-Management-System.war`.

---

## 🔑 Key Java/Web Concepts Demonstrated

- **Jakarta Servlets** – `HttpServlet`, `doGet()`, `doPost()` request handling
- **`@WebServlet` annotation** – URL-to-servlet mapping without `web.xml` servlet entries
- **JSP (JavaServer Pages)** – Dynamic HTML rendering using scriptlets and EL
- **HTTP Session management** – `HttpSession`, `setAttribute`, `getAttribute`, `invalidate`
- **`RequestDispatcher`** – Server-side forwarding to JSP views
- **`sendRedirect()`** – Client-side redirects between pages
- **JDBC with `PreparedStatement`** – SQL-injection-safe parameterized queries
- **`ResultSet`** – Iterating over database query results
- **4-Layer architecture** – Connection → Entity → DAO → Controller/View separation

---

## 👤 Author

**Siraj Mujawar**  
Group ID: `com.qsp`  
Artifact ID: `Student-Management-System`  
Version: `0.0.1-SNAPSHOT`  
Packaging: `WAR`
