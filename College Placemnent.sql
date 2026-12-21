CREATE DATABASE college_placement_db;
USE college_placement_db;

-- 1. STUDENT TABLE
CREATE TABLE student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    department VARCHAR(50) NOT NULL,
    cgpa DECIMAL(3,2) NOT NULL,
    passing_year INT NOT NULL
);
le
-- 2. COMPANY TABLE
CREATE TABLE company (
    company_id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(100) NOT NULL,
    location VARCHAR(100),
    industry VARCHAR(100)
);

-- 3. JOB TABLE
CREATE TABLE job (
    job_id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT NOT NULL,
    job_title VARCHAR(100) NOT NULL,
    package DECIMAL(10,2) NOT NULL,
    min_cgpa DECIMAL(3,2) NOT NULL,

    FOREIGN KEY (company_id)
        REFERENCES company(company_id)
);

-- 4. APPLICATION TABLE
CREATE TABLE application (
    application_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    job_id INT NOT NULL,
    apply_date DATE NOT NULL,
    status ENUM('Pending', 'Selected', 'Rejected')
        DEFAULT 'Pending',

    FOREIGN KEY (student_id)
        REFERENCES student(student_id),

    FOREIGN KEY (job_id)
        REFERENCES job(job_id),

    UNIQUE (student_id, job_id)
);

-- 5. INTERVIEW TABLE
CREATE TABLE interview (
    interview_id INT AUTO_INCREMENT PRIMARY KEY,
    application_id INT NOT NULL,
    interview_date DATETIME NOT NULL,
    round_name VARCHAR(50) NOT NULL,
    result ENUM('Pending', 'Passed', 'Failed')
        DEFAULT 'Pending',

    FOREIGN KEY (application_id)
        REFERENCES application(application_id)
);

-- 6. ADMIN TABLE
CREATE TABLE admin (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

SHOW TABLES;
DESCRIBE student;
DESCRIBE company;
DESCRIBE job;
DESCRIBE application;
DESCRIBE interview;
DESCRIBE admin;

SELECT
    TABLE_NAME,
    COLUMN_NAME,
    CONSTRAINT_NAME,
    REFERENCED_TABLE_NAME,
    REFERENCED_COLUMN_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'college_placement_db'
AND REFERENCED_TABLE_NAME IS NOT NULL;

SHOW DATABASES;
USE college_placement_db;
SHOW TABLES;

INSERT INTO student
(name, email, department, cgpa, passing_year)
VALUES
('Akash Khan', 'akash@gmail.com', 'CSE', 8.00, 2028),
('Hritwik Mondal', 'Hritwik@gmail.com', 'CSE', 9.10, 2028),
('Kumaresh Jana', 'kumaresh@gmail.com', 'CCE', 9.38, 2028),
('Zabed Khan', 'zabed@gmail.com', 'CSE', 9.40, 2028),
('Sattik Pahadi', 'sattik@gmail.com', 'CSE', 9.30, 2028),
('Rajdip Garai', 'rajdip@gmail.com', 'CSE', 8.10, 2028),
('Aniket Bhattacharya', 'aniket@gmail.com', 'ECE', 8.03, 2028),
('Amit Mondal', 'amit@gmail.com', 'ESE', 8.50, 2028),
('Subhajit Dolui', 'subhajit@gmail.com', 'IT', 7.60, 2028),
('Biswajit Sammanta', 'biswajit@gmail.com', 'CSE', 7.70, 2028);

SELECT * FROM student;

INSERT INTO company
(company_name, location, industry)
VALUES
('TCS', 'Kolkata', 'IT Services'),
('Infosys', 'Bangalore', 'IT Services'),
('Wipro', 'Kolkata', 'IT Services'),
('Accenture', 'Bangalore', 'Consulting');

INSERT INTO job
(company_id, job_title, package, min_cgpa)
VALUES
(1, 'Software Developer', 450000, 7.00),
(1, 'System Engineer', 350000, 6.50),
(2, 'Java Developer', 500000, 7.50),
(3, 'Web Developer', 400000, 7.00),
(4, 'Associate Software Engineer', 600000, 8.00);

INSERT INTO application
(student_id, job_id, apply_date, status)
VALUES
(1, 1, '2026-12-10', 'Pending'),
(2, 1, '2026-12-10', 'Selected'),
(3, 2, '2026-12-11', 'Selected'),
(4, 3, '2026-12-11', 'Pending'),
(5, 4, '2026-12-12', 'Pending'),
(6, 3, '2026-12-12', 'Selected'),
(8, 5, '2026-12-13', 'Rejected'),
(10, 1, '2026-12-13', 'Pending');

INSERT INTO interview
(application_id, interview_date, round_name, result)
VALUES
(1, '2026-12-20 10:00:00', 'Technical', 'Pending'),
(2, '2026-12-18 11:00:00', 'HR', 'Passed'),
(3, '2026-12-18 14:00:00', 'HR', 'Passed'),
(4, '2026-12-21 10:30:00', 'Technical', 'Pending'),
(5, '2026-12-22 11:00:00', 'Aptitude', 'Pending'),
(6, '2026-12-19 12:00:00', 'HR', 'Passed'),
(7, '2026-12-19 14:00:00', 'Technical', 'Failed'),
(8, '2026-12-23 10:00:00', 'Technical', 'Pending');

SELECT
    s.name AS Student_Name,
    c.company_name AS Company,
    j.job_title AS Job_Role,
    j.package AS Package,
    a.status AS Application_Status
FROM student s
JOIN application a
    ON s.student_id = a.student_id
JOIN job j
    ON a.job_id = j.job_id
JOIN company c
    ON j.company_id = c.company_id;


DESCRIBE job;
DESCRIBE company;
SELECT * FROM job;
SELECT
    j.job_id,
    c.company_name,
    j.job_title,
    j.`package`,
    j.min_cgpa
FROM job j
JOIN company c
ON j.company_id = c.company_id;

SHOW COLUMNS FROM application LIKE 'status';
SELECT DISTINCT status FROM application;

SELECT application_id, student_id, job_id, status
FROM application
ORDER BY application_id DESC;


DESCRIBE interview;
SELECT * FROM interview;
SELECT * FROM interview ORDER BY interview_id DESC LIMIT 1;

USE college_placement_db;

SELECT 'Students' AS Table_Name, COUNT(*) AS Total FROM student
UNION ALL
SELECT 'Companies', COUNT(*) FROM company
UNION ALL
SELECT 'Jobs', COUNT(*) FROM job
UNION ALL
SELECT 'Applications', COUNT(*) FROM application
UNION ALL
SELECT 'Interviews', COUNT(*) FROM interview
UNION ALL
SELECT 'Admins', COUNT(*) FROM admin;
