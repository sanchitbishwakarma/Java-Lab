``` SQL
-- Create database
CREATE DATABASE StudentDB;

-- Use database
USE StudentDB;

-- Create students table
CREATE TABLE students (
id INT PRIMARY KEY AUTO_INCREMENT,
name VARCHAR(50),
age INT,
course VARCHAR(50)
);

-- Insert sample data
INSERT INTO students (name, age, course) VALUES
('Alice', 20, 'Computer Science'),
('Bob', 21, 'Mathematics'),
('Charlie', 19, 'Physics'),
('Diana', 22, 'Chemistry'),
('Edward', 20, 'Biology');
```