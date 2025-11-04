# School Management System

A comprehensive Java-based School Management System using JDBC and MySQL for managing students, teachers, classes, attendance, and grades.

## Features

### 1. Student Management
- Student admission and registration
- Student profile management
- Class assignment and tracking
- Parent contact information
- Student status management (Active/Inactive)

### 2. Teacher Management
- Teacher hiring and profile management
- Subject assignment
- Salary management
- Employee ID tracking
- Contact information management

### 3. Class Management
- Class creation and management
- Section-wise organization
- Class teacher assignment
- Capacity management

### 4. Attendance Management
- Daily attendance marking
- Attendance status tracking (Present/Absent/Late)
- Attendance percentage calculation
- Attendance reports and history
- Date-wise attendance viewing

### 5. Grade Management
- Exam and assignment grade recording
- Multiple exam types (Quiz, Midterm, Final, Assignment)
- Subject-wise grade tracking
- Grade calculation and reporting

### 6. Fee Management
- Fee structure management
- Payment tracking
- Due date management
- Fee status monitoring (Pending/Paid/Overdue)

## Technology Stack

- **Java 8+** - Core programming language
- **JDBC** - Database connectivity
- **MySQL** - Database management system
- **Console-based UI** - User interface

## Project Structure

```
school-management-system/
├── src/
│   └── com/
│       └── school/
│           ├── model/          # Data models (Student, Teacher, etc.)
│           ├── dao/            # Data Access Objects
│           ├── service/        # Business logic layer
│           ├── util/           # Utility classes
│           └── ui/             # User interface classes
├── database/
│   └── schema.sql             # Database schema and sample data
└── README.md
```

## Setup Instructions

### Prerequisites
- Java 8 or higher
- MySQL Server 5.7 or higher
- MySQL JDBC Driver (mysql-connector-java)

### Database Setup
1. Install and start MySQL server
2. Create the database and tables:
   ```sql
   mysql -u root -p < database/schema.sql
   ```

### Application Setup
1. Download the project files
2. Update database connection details in `DatabaseConnection.java`:
   ```java
   private static final String USERNAME = "your_username";
   private static final String PASSWORD = "your_password";
   ```

### Running the Application
```bash
# Compile
javac -cp "mysql-connector-java.jar" src/com/school/**/*.java

# Run
java -cp ".:mysql-connector-java.jar" com.school.ui.SchoolManagementApp
```

## Usage

### Main Menu Options
1. **Student Management**
   - Admit new students
   - View student details
   - List all students
   - View students by class

2. **Teacher Management**
   - Hire new teachers
   - View teacher details
   - List all teachers

3. **Attendance Management**
   - Mark daily attendance
   - View today's attendance
   - Generate attendance reports

## Database Schema

### Key Tables
- `students` - Student information and profiles
- `teachers` - Teacher information and employment details
- `classes` - Class structure and organization
- `attendance` - Daily attendance records
- `grades` - Student grades and exam results
- `fees` - Fee structure and payment tracking
- `subjects` - Subject catalog and credits

## Sample Data

The system includes sample data:
- 4 teachers with different subjects
- 4 classes with sections
- 4 students across different classes
- 5 subjects with credit hours

## Key Features

### Student Management
- Unique roll number system
- Parent contact tracking
- Class assignment
- Admission date recording

### Attendance System
- Daily attendance marking
- Multiple status options (Present/Absent/Late)
- Attendance percentage calculation
- Historical attendance reports

### Teacher Management
- Employee ID system
- Subject specialization
- Salary management
- Hire date tracking

## Future Enhancements

- Web-based user interface
- Grade calculation and report cards
- Fee payment integration
- Parent portal access
- SMS/Email notifications
- Timetable management
- Library management integration
- Transport management
- Exam scheduling system

## Sample Usage

```java
// Admit a new student
service.admitStudent("2024005", "John", "Doe", LocalDate.of(2018, 6, 15), 
                    "Male", 1, "Jane Doe", "555-1234", "123 Main St");

// Mark attendance
service.markStudentAttendance(1, 1, LocalDate.now(), "Present", "");

// Calculate attendance percentage
double percentage = service.calculateAttendancePercentage(1, 
                   LocalDate.now().minusDays(30), LocalDate.now());
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is open source and available under the MIT License.

## Contact

For questions or support, please create an issue in the GitHub repository.