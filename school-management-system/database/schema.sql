CREATE DATABASE IF NOT EXISTS school_management;
USE school_management;

-- Students table
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    roll_number VARCHAR(20) UNIQUE NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('Male', 'Female') NOT NULL,
    class_id INT NOT NULL,
    parent_name VARCHAR(100) NOT NULL,
    parent_phone VARCHAR(15) NOT NULL,
    address TEXT,
    admission_date DATE DEFAULT (CURRENT_DATE),
    status ENUM('Active', 'Inactive') DEFAULT 'Active'
);

-- Classes table
CREATE TABLE classes (
    class_id INT PRIMARY KEY AUTO_INCREMENT,
    class_name VARCHAR(50) NOT NULL,
    section VARCHAR(10) NOT NULL,
    class_teacher_id INT,
    capacity INT DEFAULT 40,
    UNIQUE KEY unique_class_section (class_name, section)
);

-- Teachers table
CREATE TABLE teachers (
    teacher_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_id VARCHAR(20) UNIQUE NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    salary DECIMAL(10,2) NOT NULL,
    hire_date DATE DEFAULT (CURRENT_DATE),
    status ENUM('Active', 'Inactive') DEFAULT 'Active'
);

-- Subjects table
CREATE TABLE subjects (
    subject_id INT PRIMARY KEY AUTO_INCREMENT,
    subject_name VARCHAR(100) NOT NULL,
    subject_code VARCHAR(20) UNIQUE NOT NULL,
    credits INT DEFAULT 1
);

-- Attendance table
CREATE TABLE attendance (
    attendance_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    class_id INT NOT NULL,
    attendance_date DATE NOT NULL,
    status ENUM('Present', 'Absent', 'Late') NOT NULL,
    remarks TEXT,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (class_id) REFERENCES classes(class_id),
    UNIQUE KEY unique_attendance (student_id, attendance_date)
);

-- Grades table
CREATE TABLE grades (
    grade_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    subject_id INT NOT NULL,
    exam_type ENUM('Quiz', 'Midterm', 'Final', 'Assignment') NOT NULL,
    marks_obtained DECIMAL(5,2) NOT NULL,
    total_marks DECIMAL(5,2) NOT NULL,
    exam_date DATE NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (subject_id) REFERENCES subjects(subject_id)
);

-- Fees table
CREATE TABLE fees (
    fee_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    fee_type ENUM('Tuition', 'Transport', 'Library', 'Lab', 'Other') NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    due_date DATE NOT NULL,
    paid_date DATE NULL,
    status ENUM('Pending', 'Paid', 'Overdue') DEFAULT 'Pending',
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);

-- Add foreign key constraints
ALTER TABLE students ADD FOREIGN KEY (class_id) REFERENCES classes(class_id);
ALTER TABLE classes ADD FOREIGN KEY (class_teacher_id) REFERENCES teachers(teacher_id);

-- Insert sample data
INSERT INTO teachers (employee_id, first_name, last_name, subject, phone, email, salary) VALUES
('T001', 'John', 'Smith', 'Mathematics', '555-0101', 'john.smith@school.com', 50000.00),
('T002', 'Sarah', 'Johnson', 'English', '555-0102', 'sarah.johnson@school.com', 48000.00),
('T003', 'Mike', 'Brown', 'Science', '555-0103', 'mike.brown@school.com', 52000.00),
('T004', 'Lisa', 'Davis', 'History', '555-0104', 'lisa.davis@school.com', 47000.00);

INSERT INTO classes (class_name, section, class_teacher_id, capacity) VALUES
('Grade 1', 'A', 1, 30),
('Grade 1', 'B', 2, 30),
('Grade 2', 'A', 3, 35),
('Grade 3', 'A', 4, 35);

INSERT INTO subjects (subject_name, subject_code, credits) VALUES
('Mathematics', 'MATH101', 3),
('English', 'ENG101', 3),
('Science', 'SCI101', 3),
('History', 'HIST101', 2),
('Physical Education', 'PE101', 1);

INSERT INTO students (roll_number, first_name, last_name, date_of_birth, gender, class_id, parent_name, parent_phone, address) VALUES
('2024001', 'Alice', 'Wilson', '2018-05-15', 'Female', 1, 'Robert Wilson', '555-1001', '123 Main St'),
('2024002', 'Bob', 'Taylor', '2018-03-22', 'Male', 1, 'Jennifer Taylor', '555-1002', '456 Oak Ave'),
('2024003', 'Carol', 'Anderson', '2017-08-10', 'Female', 2, 'David Anderson', '555-1003', '789 Pine Rd'),
('2024004', 'Daniel', 'Martinez', '2016-12-05', 'Male', 3, 'Maria Martinez', '555-1004', '321 Elm St');