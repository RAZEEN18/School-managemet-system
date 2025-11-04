package com.school.ui;

import com.school.service.SchoolService;
import com.school.model.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class SchoolManagementApp {
    private SchoolService service;
    private Scanner scanner;
    
    public SchoolManagementApp() {
        this.service = new SchoolService();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("=== School Management System ===");
        
        while (true) {
            displayMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    studentManagement();
                    break;
                case 2:
                    teacherManagement();
                    break;
                case 3:
                    attendanceManagement();
                    break;
                case 4:
                    System.out.println("Thank you for using School Management System!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void displayMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Student Management");
        System.out.println("2. Teacher Management");
        System.out.println("3. Attendance Management");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private void studentManagement() {
        System.out.println("\n=== Student Management ===");
        System.out.println("1. Admit New Student");
        System.out.println("2. View Student Details");
        System.out.println("3. View All Students");
        System.out.println("4. View Students by Class");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                admitStudent();
                break;
            case 2:
                viewStudentDetails();
                break;
            case 3:
                viewAllStudents();
                break;
            case 4:
                viewStudentsByClass();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void admitStudent() {
        System.out.println("\n=== Admit New Student ===");
        System.out.print("Roll Number: ");
        String rollNumber = scanner.nextLine();
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Date of Birth (YYYY-MM-DD): ");
        LocalDate dob = LocalDate.parse(scanner.nextLine());
        System.out.print("Gender (Male/Female): ");
        String gender = scanner.nextLine();
        System.out.print("Class ID: ");
        int classId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Parent Name: ");
        String parentName = scanner.nextLine();
        System.out.print("Parent Phone: ");
        String parentPhone = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        
        if (service.admitStudent(rollNumber, firstName, lastName, dob, gender, classId, parentName, parentPhone, address)) {
            System.out.println("Student admitted successfully!");
        } else {
            System.out.println("Failed to admit student.");
        }
    }
    
    private void viewStudentDetails() {
        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        Student student = service.findStudent(studentId);
        service.displayStudentInfo(student);
    }
    
    private void viewAllStudents() {
        List<Student> students = service.getAllStudents();
        System.out.println("\n=== All Students ===");
        for (Student student : students) {
            System.out.printf("ID: %d | %s | Class: %d | Parent: %s%n",
                student.getStudentId(), student, student.getClassId(), student.getParentName());
        }
    }
    
    private void viewStudentsByClass() {
        System.out.print("Enter Class ID: ");
        int classId = scanner.nextInt();
        List<Student> students = service.getClassStudents(classId);
        System.out.println("\n=== Students in Class " + classId + " ===");
        for (Student student : students) {
            System.out.println(student);
        }
    }
    
    private void teacherManagement() {
        System.out.println("\n=== Teacher Management ===");
        System.out.println("1. Hire New Teacher");
        System.out.println("2. View Teacher Details");
        System.out.println("3. View All Teachers");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                hireTeacher();
                break;
            case 2:
                viewTeacherDetails();
                break;
            case 3:
                viewAllTeachers();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void hireTeacher() {
        System.out.println("\n=== Hire New Teacher ===");
        System.out.print("Employee ID: ");
        String employeeId = scanner.nextLine();
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Subject: ");
        String subject = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Salary: ");
        BigDecimal salary = scanner.nextBigDecimal();
        
        if (service.hireTeacher(employeeId, firstName, lastName, subject, phone, email, salary)) {
            System.out.println("Teacher hired successfully!");
        } else {
            System.out.println("Failed to hire teacher.");
        }
    }
    
    private void viewTeacherDetails() {
        System.out.print("Enter Teacher ID: ");
        int teacherId = scanner.nextInt();
        Teacher teacher = service.findTeacher(teacherId);
        service.displayTeacherInfo(teacher);
    }
    
    private void viewAllTeachers() {
        List<Teacher> teachers = service.getAllTeachers();
        System.out.println("\n=== All Teachers ===");
        for (Teacher teacher : teachers) {
            System.out.printf("ID: %d | %s | Salary: $%.2f%n",
                teacher.getTeacherId(), teacher, teacher.getSalary());
        }
    }
    
    private void attendanceManagement() {
        System.out.println("\n=== Attendance Management ===");
        System.out.println("1. Mark Attendance");
        System.out.println("2. View Today's Attendance");
        System.out.println("3. View Student Attendance Report");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                markAttendance();
                break;
            case 2:
                viewTodayAttendance();
                break;
            case 3:
                viewAttendanceReport();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void markAttendance() {
        System.out.println("\n=== Mark Attendance ===");
        System.out.print("Student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Class ID: ");
        int classId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Date (YYYY-MM-DD) or press Enter for today: ");
        String dateStr = scanner.nextLine();
        LocalDate date = dateStr.isEmpty() ? LocalDate.now() : LocalDate.parse(dateStr);
        System.out.print("Status (Present/Absent/Late): ");
        String status = scanner.nextLine();
        System.out.print("Remarks (optional): ");
        String remarks = scanner.nextLine();
        
        if (service.markStudentAttendance(studentId, classId, date, status, remarks)) {
            System.out.println("Attendance marked successfully!");
        } else {
            System.out.println("Failed to mark attendance.");
        }
    }
    
    private void viewTodayAttendance() {
        List<Attendance> attendanceList = service.getTodayAttendance();
        System.out.println("\n=== Today's Attendance ===");
        for (Attendance attendance : attendanceList) {
            System.out.printf("Student ID: %d | Class: %d | Status: %s%n",
                attendance.getStudentId(), attendance.getClassId(), attendance.getStatus());
        }
    }
    
    private void viewAttendanceReport() {
        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Start Date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(scanner.nextLine());
        System.out.print("End Date (YYYY-MM-DD): ");
        LocalDate endDate = LocalDate.parse(scanner.nextLine());
        
        service.displayAttendanceReport(studentId, startDate, endDate);
    }
    
    public static void main(String[] args) {
        new SchoolManagementApp().start();
    }
}