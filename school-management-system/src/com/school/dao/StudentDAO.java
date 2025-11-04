package com.school.dao;

import com.school.model.Student;
import com.school.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (roll_number, first_name, last_name, date_of_birth, gender, class_id, parent_name, parent_phone, address) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getRollNumber());
            stmt.setString(2, student.getFirstName());
            stmt.setString(3, student.getLastName());
            stmt.setDate(4, Date.valueOf(student.getDateOfBirth()));
            stmt.setString(5, student.getGender());
            stmt.setInt(6, student.getClassId());
            stmt.setString(7, student.getParentName());
            stmt.setString(8, student.getParentPhone());
            stmt.setString(9, student.getAddress());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }
    
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY roll_number";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setRollNumber(rs.getString("roll_number"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setParentName(rs.getString("parent_name"));
                student.setParentPhone(rs.getString("parent_phone"));
                student.setAddress(rs.getString("address"));
                student.setAdmissionDate(rs.getDate("admission_date").toLocalDate());
                student.setStatus(rs.getString("status"));
                students.add(student);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving students: " + e.getMessage());
        }
        return students;
    }
    
    public Student getStudentById(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setRollNumber(rs.getString("roll_number"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setParentName(rs.getString("parent_name"));
                student.setParentPhone(rs.getString("parent_phone"));
                student.setAddress(rs.getString("address"));
                student.setAdmissionDate(rs.getDate("admission_date").toLocalDate());
                student.setStatus(rs.getString("status"));
                return student;
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving student: " + e.getMessage());
        }
        return null;
    }
    
    public List<Student> getStudentsByClass(int classId) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE class_id = ? AND status = 'Active' ORDER BY roll_number";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, classId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setRollNumber(rs.getString("roll_number"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
                student.setGender(rs.getString("gender"));
                student.setClassId(rs.getInt("class_id"));
                student.setParentName(rs.getString("parent_name"));
                student.setParentPhone(rs.getString("parent_phone"));
                student.setAddress(rs.getString("address"));
                student.setAdmissionDate(rs.getDate("admission_date").toLocalDate());
                student.setStatus(rs.getString("status"));
                students.add(student);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving students by class: " + e.getMessage());
        }
        return students;
    }
}