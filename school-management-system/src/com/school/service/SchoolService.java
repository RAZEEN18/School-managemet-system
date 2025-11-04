package com.school.service;

import com.school.dao.*;
import com.school.model.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SchoolService {
    private StudentDAO studentDAO;
    private TeacherDAO teacherDAO;
    private AttendanceDAO attendanceDAO;
    
    public SchoolService() {
        this.studentDAO = new StudentDAO();
        this.teacherDAO = new TeacherDAO();
        this.attendanceDAO = new AttendanceDAO();
    }
    
    // Student Services
    public boolean admitStudent(String rollNumber, String firstName, String lastName, LocalDate dateOfBirth,
                               String gender, int classId, String parentName, String parentPhone, String address) {
        Student student = new Student(rollNumber, firstName, lastName, dateOfBirth, gender, classId, parentName, parentPhone, address);
        return studentDAO.addStudent(student);
    }
    
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }
    
    public Student findStudent(int studentId) {
        return studentDAO.getStudentById(studentId);
    }
    
    public List<Student> getClassStudents(int classId) {
        return studentDAO.getStudentsByClass(classId);
    }
    
    // Teacher Services
    public boolean hireTeacher(String employeeId, String firstName, String lastName, String subject,
                              String phone, String email, BigDecimal salary) {
        Teacher teacher = new Teacher(employeeId, firstName, lastName, subject, phone, email, salary);
        return teacherDAO.addTeacher(teacher);
    }
    
    public List<Teacher> getAllTeachers() {
        return teacherDAO.getAllTeachers();
    }
    
    public Teacher findTeacher(int teacherId) {
        return teacherDAO.getTeacherById(teacherId);
    }
    
    // Attendance Services
    public boolean markStudentAttendance(int studentId, int classId, LocalDate date, String status, String remarks) {
        Attendance attendance = new Attendance(studentId, classId, date, status);
        attendance.setRemarks(remarks);
        return attendanceDAO.markAttendance(attendance);
    }
    
    public List<Attendance> getTodayAttendance() {
        return attendanceDAO.getAttendanceByDate(LocalDate.now());
    }
    
    public List<Attendance> getStudentAttendanceHistory(int studentId, LocalDate startDate, LocalDate endDate) {
        return attendanceDAO.getStudentAttendance(studentId, startDate, endDate);
    }
    
    public double calculateAttendancePercentage(int studentId, LocalDate startDate, LocalDate endDate) {
        return attendanceDAO.getAttendancePercentage(studentId, startDate, endDate);
    }
    
    // Utility Methods
    public void displayStudentInfo(Student student) {
        if (student != null) {
            System.out.println("=== Student Information ===");
            System.out.println("Roll Number: " + student.getRollNumber());
            System.out.println("Name: " + student.getFirstName() + " " + student.getLastName());
            System.out.println("Date of Birth: " + student.getDateOfBirth());
            System.out.println("Gender: " + student.getGender());
            System.out.println("Class ID: " + student.getClassId());
            System.out.println("Parent: " + student.getParentName());
            System.out.println("Parent Phone: " + student.getParentPhone());
            System.out.println("Address: " + student.getAddress());
            System.out.println("Admission Date: " + student.getAdmissionDate());
            System.out.println("Status: " + student.getStatus());
        }
    }
    
    public void displayTeacherInfo(Teacher teacher) {
        if (teacher != null) {
            System.out.println("=== Teacher Information ===");
            System.out.println("Employee ID: " + teacher.getEmployeeId());
            System.out.println("Name: " + teacher.getFirstName() + " " + teacher.getLastName());
            System.out.println("Subject: " + teacher.getSubject());
            System.out.println("Phone: " + teacher.getPhone());
            System.out.println("Email: " + teacher.getEmail());
            System.out.println("Salary: $" + teacher.getSalary());
            System.out.println("Hire Date: " + teacher.getHireDate());
            System.out.println("Status: " + teacher.getStatus());
        }
    }
    
    public void displayAttendanceReport(int studentId, LocalDate startDate, LocalDate endDate) {
        List<Attendance> attendanceList = getStudentAttendanceHistory(studentId, startDate, endDate);
        double percentage = calculateAttendancePercentage(studentId, startDate, endDate);
        
        System.out.println("=== Attendance Report ===");
        System.out.println("Student ID: " + studentId);
        System.out.println("Period: " + startDate + " to " + endDate);
        System.out.printf("Attendance Percentage: %.2f%%%n", percentage);
        System.out.println("\nDaily Attendance:");
        
        for (Attendance attendance : attendanceList) {
            System.out.printf("%s: %s%n", attendance.getAttendanceDate(), attendance.getStatus());
        }
    }
}