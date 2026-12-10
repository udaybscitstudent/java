# ☕ JDBC (Java Database Connectivity)

## 📌 Introduction

**JDBC (Java Database Connectivity)** is a Java API that allows Java applications to connect and communicate with databases such as MySQL, Oracle, PostgreSQL, and MariaDB.

It is used to perform database operations such as:
- Insert records
- Retrieve records
- Update records
- Delete records

These operations are commonly known as **CRUD operations**.

---

## 📂 Folder Structure

```text
JDBC/
│
├── README.md
│
├── 01_Connection/
│   └── JDBCConnection.java
│
├── 02_Statement/
│   └── StatementExample.java
│
├── 03_PreparedStatement/
│   └── PreparedStatementExample.java
│
├── 04_ResultSet/
│   └── ResultSetExample.java
│
├── 05_CRUD_Operations/
│   ├── Insert.java
│   ├── Read.java
│   ├── Update.java
│   └── Delete.java
│
├── 06_CallableStatement/
│   └── CallableExample.java
│
├── 07_Transaction_Management/
│   └── TransactionExample.java
│
└── 08_Batch_Processing/
    └── BatchExample.java
```

---

## 🎯 Features of JDBC

1. Database connectivity.
2. Platform independent.
3. Supports SQL queries.
4. Supports CRUD operations.
5. Provides transaction management.
6. Supports multiple databases.
7. Secure database communication using PreparedStatement.

---

## 🏗️ JDBC Architecture

```text
+----------------------+
|   Java Application   |
+----------------------+
           |
           v
+----------------------+
|       JDBC API       |
+----------------------+
           |
           v
+----------------------+
|   Driver Manager     |
+----------------------+
           |
           v
+----------------------+
|     JDBC Driver      |
+----------------------+
           |
           v
+----------------------+
|      Database        |
+----------------------+
```

---

## 🚗 Types of JDBC Drivers

| Driver | Name | Description |
|---|---|---|
| Type 1 | JDBC-ODBC Bridge | Converts JDBC calls into ODBC calls. |
| Type 2 | Native API Driver | Uses database-specific native libraries. |
| Type 3 | Network Protocol Driver | Uses middleware to communicate with databases. |
| Type 4 | Thin Driver | Directly communicates with the database. |

**Note:** Type 4 drivers are commonly used in modern Java applications.

---

## 📚 Important JDBC Interfaces and Classes

| Interface/Class | Description |
|---|---|
| DriverManager | Manages database drivers and connections. |
| Connection | Establishes a connection with the database. |
| Statement | Executes simple SQL queries. |
| PreparedStatement | Executes parameterized SQL queries. |
| CallableStatement | Executes stored procedures. |
| ResultSet | Stores query results. |
| SQLException | Handles database-related exceptions. |

---

## 🔄 Steps to Connect Java with a Database

1. Import JDBC packages.
2. Load and register the JDBC driver (when required).
3. Establish a database connection.
4. Create a Statement or PreparedStatement.
5. Execute SQL queries.
6. Process the result.
7. Close database resources.

---

## 💻 JDBC Connection Example (MySQL)

```java
import java.sql.*;

public class JDBCConnection {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student";
        String username = "root";
        String password = "";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

---

## 🔍 Types of JDBC Statements

### 1. Statement

Used to execute simple SQL queries.

```java
Statement st = con.createStatement();

ResultSet rs = st.executeQuery("SELECT * FROM student");
```

### 2. PreparedStatement

Used to execute parameterized SQL queries.

```java
PreparedStatement ps = con.prepareStatement(
    "INSERT INTO student VALUES (?, ?)"
);

ps.setInt(1, 101);
ps.setString(2, "Uday");

ps.executeUpdate();
```

### 3. CallableStatement

Used to execute stored procedures.

```java
CallableStatement cs = con.prepareCall("{call getStudents()}");

cs.execute();
```

---

## 🔨 CRUD Operations in JDBC

CRUD stands for:

| Operation | SQL Command | Description |
|---|---|---|
| Create | INSERT | Insert new records. |
| Read | SELECT | Retrieve records. |
| Update | UPDATE | Modify existing records. |
| Delete | DELETE | Remove records. |

---

## ⚖️ Difference Between Statement and PreparedStatement

| Statement | PreparedStatement |
|---|---|
| Used for simple SQL queries. | Used for parameterized queries. |
| SQL query is passed during execution. | SQL query is prepared in advance. |
| Less suitable for repeated parameterized queries. | Suitable for repeated parameterized queries. |
| Can be vulnerable to SQL injection when concatenating user input. | Helps prevent SQL injection through parameter binding. |

---

## 🔐 Exception Handling in JDBC

JDBC uses `SQLException` to handle database-related errors.

```java
try {
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/student",
        "root",
        ""
    );

} catch (SQLException e) {
    System.out.println("Database Error: " + e.getMessage());
}
```

---

## 📂 JDBC Packages

```java
import java.sql.*;
import javax.sql.*;
```

- `java.sql` – Provides core JDBC interfaces and classes.
- `javax.sql` – Provides additional database connectivity features.

---

## ⭐ Advantages of JDBC

1. Easy database connectivity.
2. Supports multiple database systems.
3. Supports SQL operations.
4. Provides transaction management.
5. Supports batch processing.
6. Provides exception handling.
7. Supports secure parameterized queries.

---

## 📌 Conclusion

JDBC is an important Java technology used to connect Java applications with relational databases. It provides interfaces and classes to execute SQL queries and perform database operations efficiently.

**Learning JDBC is an important step toward developing Java-based database applications.**

---

## 👨‍💻 Author

**Uday Kumar**

Learning Java | JDBC | SQL | Database Management