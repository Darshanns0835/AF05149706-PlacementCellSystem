# 🎓 Placement Cell Management System

A console-based **Java + JDBC** application to manage student placements, company records, and placement drives — built using the **DAO (Data Access Object)** design pattern with a MySQL backend.

---

## 📁 Project Structure

```
PlacementCellSystem/
├── src/
│   └── com/placement/
│       ├── DBConnection.java        # Database connection utility
│       ├── Student.java             # Student model (POJO)
│       ├── Company.java             # Company model (POJO)
│       ├── PlacementRecord.java     # Placement record model (POJO)
│       ├── StudentDAO.java          # CRUD operations for students
│       ├── CompanyDAO.java          # CRUD operations for companies
│       ├── PlacementDAO.java        # Placement recording + reports
│       └── Main.java                # Entry point & CLI menu
├── schema.sql                       # Database schema (run this first)
├── mysql-connector-j-8.x.jar        # JDBC driver (add to classpath)
└── README.md
```

---

## 🛠️ Tech Stack

| Technology | Details |
|---|---|
| Language | Java 17+ |
| Database | MySQL 8.x |
| Connectivity | JDBC (Java Database Connectivity) |
| IDE | Eclipse / IntelliJ IDEA |
| Pattern | DAO (Data Access Object) |
| Package | `com.placement` |

---

## ⚙️ Prerequisites

- Java JDK 17 or higher
- MySQL Server 8.x running locally
- MySQL JDBC Driver (`mysql-connector-j-8.x.jar`)
- Eclipse IDE (or any Java IDE)

---

## 🚀 Setup & Installation

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/PlacementCellSystem.git
cd PlacementCellSystem
```

### 2. Set Up the Database

Open MySQL and run the schema file:

```bash
mysql -u root -p < schema.sql
```

Or paste the contents of `schema.sql` directly into MySQL Workbench and execute.

### 3. Configure Database Credentials

Open `src/com/placement/DBConnection.java` and update:

```java
private static final String URL      = "jdbc:mysql://localhost:3306/placement_cell";
private static final String USER     = "root";
private static final String PASSWORD = "your_password";  // ← change this
```

### 4. Add JDBC Driver to Classpath

**In Eclipse:**
1. Right-click project → **Build Path** → **Configure Build Path**
2. Click **Add External JARs...**
3. Select `mysql-connector-j-8.x.jar`
4. Click **Apply and Close**

### 5. Compile & Run

**From terminal:**

```bash
# Compile
javac -cp ".;mysql-connector-j-8.0.33.jar" src/com/placement/*.java -d out/

# Run
java -cp ".;mysql-connector-j-8.0.33.jar;out/" com.placement.Main
```

**In Eclipse:** Right-click `Main.java` → **Run As** → **Java Application**

---

## 🗃️ Database Schema

```sql
-- Students
CREATE TABLE students (
    student_id  INT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(100) UNIQUE NOT NULL,
    branch      VARCHAR(50),
    cgpa        DECIMAL(4,2),
    phone       VARCHAR(15),
    is_placed   BOOLEAN DEFAULT FALSE
);

-- Companies
CREATE TABLE companies (
    company_id    INT PRIMARY KEY AUTO_INCREMENT,
    name          VARCHAR(100) NOT NULL,
    domain        VARCHAR(100),
    package_lpa   DECIMAL(5,2),
    contact_email VARCHAR(100)
);

-- Placement Records (links students ↔ companies)
CREATE TABLE placement_records (
    record_id   INT PRIMARY KEY AUTO_INCREMENT,
    student_id  INT,
    company_id  INT,
    offer_date  DATE,
    role        VARCHAR(100),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (company_id) REFERENCES companies(company_id)
);
```

---

## 📋 Features

### 👨‍🎓 Student Management
- Add a new student
- View all students
- Search student by ID
- Search students by branch
- Update CGPA
- Delete student

### 🏢 Company Management
- Add a new company
- View all companies
- Delete a company

### 🤝 Placement Management
- Record a new placement *(uses JDBC Transaction)*
- View all placements *(3-table JOIN query)*
- View placement statistics *(COUNT, AVG aggregates)*

---

## 💡 Key JDBC Concepts Demonstrated

| Concept | Where Used |
|---|---|
| `PreparedStatement` | All INSERT / UPDATE / DELETE operations |
| `Statement` | Simple SELECT * queries |
| `ResultSet` | Reading and mapping rows from DB |
| **Transactions** | `recordPlacement()` — atomic 2-step operation |
| **Rollback** | Reverts changes if transaction fails |
| **JOIN Query** | `viewAllPlacements()` — 3-table join |
| **Aggregate SQL** | `showStats()` — COUNT, AVG |
| `try-with-resources` | Auto-closes Connection/Statement/ResultSet |

---

## 🖥️ Sample Console Output

```
=== PLACEMENT CELL MANAGEMENT SYSTEM ===

1. Student  2. Company  3. Placement  4. Stats  0. Exit
Enter choice: 4

======= Placement Statistics =======
Total Students   : 25
Placed Students  : 18
Unplaced Students: 7
Total Companies  : 10
Avg Package (LPA): 8.45
Placement Rate   : 72.0%
=====================================
```

---

## 🏗️ Architecture

```
Main.java  (User Input / CLI Menu)
    │
    ├──► StudentDAO.java   ──► DBConnection ──► MySQL (students table)
    ├──► CompanyDAO.java   ──► DBConnection ──► MySQL (companies table)
    └──► PlacementDAO.java ──► DBConnection ──► MySQL (placement_records table)
              │
         Uses Transaction
         (commit / rollback)
```

---

## 📌 Notes

- All SQL queries use `PreparedStatement` to prevent **SQL injection**
- The `recordPlacement()` method uses a **JDBC Transaction** — it atomically inserts the placement record AND marks the student as placed. If either operation fails, both are rolled back
- The project uses **package** `com.placement` — ensure `module-info.java` is either deleted or updated to export this package if using Java modules

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

---

## 🙋‍♂️ Author

**Your Name**
- GitHub: [@your-username](https://github.com/your-username)
- Email: your.email@example.com

---

> Built as part of a Java & JDBC learning project. Contributions and suggestions are welcome!
