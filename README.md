# College Placement & Recruitment Management System

A database-driven application developed to simplify and manage the college placement and recruitment process. The system helps placement officers manage student records, company details, job opportunities, applications and interview schedules through a centralized platform.

## Overview

The College Placement & Recruitment Management System is designed to make campus recruitment more organized and efficient by maintaining all placement-related information in one place.

The system focuses on two user roles:

- **Admin / Placement Officer:** Manages students, companies, job openings, applications and interviews.
- **Student:** Views eligible job opportunities, applies for jobs and tracks application and interview progress.

## Key Features

### 1. Admin Management
- Admin Login
- View placement-related information
- View total students, companies, jobs and applications
- View selected students
- View upcoming interviews
- Logout

### 2. Student Management
- Add new students
- View all registered students
- Search student records
- Update student information
- Update student CGPA
- Delete student records

### 3. Company Management
- Add new companies
- View all companies
- Search company records
- Update company information
- Delete company records

### 4. Job Management
- Add new job openings
- View all job openings
- Search jobs
- Update job details
- Delete job openings
- Set salary package
- Set minimum CGPA requirement
- Associate job openings with companies

### 5. Application Management
- View all applications
- View applications by student
- View applications by company
- Update application status
- Delete applications
- Track application status:
  - Pending
  - Selected
  - Rejected

### 6. Interview Management
- Schedule interviews
- View all interview schedules
- View interviews by student
- Update interview date and time
- Update interview rounds
- Update interview results
- Delete interview schedules
- Interview results:
  - Pending
  - Passed
  - Failed

### 7. Student Management Portal
- Student Login
- View personal profile
- Browse available job opportunities
- Check job eligibility based on CGPA
- Apply for jobs
- View applied jobs
- Track application status
- View interview schedules
- View interview results
- Logout

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| JDBC | Database connectivity |
| MySQL | Relational database |
| Apache Maven | Project and dependency management |
| Visual Studio Code | Development environment |

## Database Design

The system uses a MySQL database named `college_placement_db`.

### Database Tables

| Table | Description |
|---|---|
| `student` | Stores student information |
| `company` | Stores company details |
| `job` | Stores job openings and eligibility criteria |
| `application` | Stores student job applications |
| `interview` | Stores interview schedules and results |
| `admin` | Stores administrator credentials |

### Database Relationships

- One company can have multiple job openings.
- One student can submit multiple job applications.
- One job can receive applications from multiple students.
- One application can have multiple interview records.
- Duplicate applications for the same student and job are prevented through a unique constraint.

## Project Structure

```text
college-placement-system/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── placement/
│                   ├── config/
│                   │   └── DBConnection.java
│                   │
│                   ├── dao/
│                   │   ├── StudentDAO.java
│                   │   ├── CompanyDAO.java
│                   │   ├── JobDAO.java
│                   │   ├── ApplicationDAO.java
│                   │   └── InterviewDAO.java
│                   │
│                   └── Main.java
│
├── pom.xml
└── README.md
```

## Installation & Setup

### Prerequisites

Make sure the following software is installed:

- Java JDK 17 or later
- MySQL Server
- MySQL Workbench
- Apache Maven
- Visual Studio Code

### Step 1: Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
```

### Step 2: Open the Project

```bash
cd college-placement-system
```

### Step 3: Create the Database

Open MySQL Workbench and execute the SQL script to create the database and required tables.

```sql
CREATE DATABASE college_placement_db;
USE college_placement_db;
```

Create the remaining tables using the database schema provided in the project.

### Step 4: Configure Database Connection

Open:

```text
src/main/java/com/placement/config/DBConnection.java
```

Configure the MySQL connection using your local database credentials.

Update the database URL, username and password as required.

**Note:** Do not upload your actual database password or other sensitive credentials to GitHub.

### Step 5: Run the Application

Open the terminal inside the project directory and execute:

```bash
mvn clean compile exec:java
```

## Development Status

- [x] MySQL database created
- [x] Database tables and relationships created
- [x] Java JDBC connectivity established
- [x] Student Management DAO
- [x] Company Management DAO
- [x] Job Management DAO
- [x] Application Management DAO
- [x] Interview Management DAO
- [x] Integrated console-based main menu
- [ ] Admin authentication
- [ ] Student authentication
- [ ] Advanced search and filtering

## Future Scope

- Implement secure admin and student authentication.
- Introduce advanced placement statistics and reporting.
- Improve search and filtering capabilities.
- Add stronger input validation and error handling.

## Author

**Kumaresh Jana**

B.Tech – Computer Science and Engineering

JIS University

---

*Developed as a DBMS academic project to demonstrate database design, SQL queries, relational database management and Java JDBC integration.*
