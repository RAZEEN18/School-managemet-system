package com.school.dao;

import com.school.model.Teacher;
import com.school.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {
    
    public boolean addTeacher(Teacher teacher) {
        String sql = "INSERT INTO teachers (employee_id, first_name, last_name, subject, phone, email, salary) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, teacher.getEmployeeId());
            stmt.setString(2, teacher.getFirstName());
            stmt.setString(3, teacher.getLastName());
            stmt.setString(4, teacher.getSubject());
            stmt.setString(5, teacher.getPhone());
            stmt.setString(6, teacher.getEmail());
            stmt.setBigDecimal(7, teacher.getSalary());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding teacher: " + e.getMessage());
            return false;
        }
    }
    
    public List<Teacher> getAllTeachers() {
        List<Teacher> teachers = new ArrayList<>();
        String sql = "SELECT * FROM teachers ORDER BY employee_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Teacher teacher = new Teacher();
                teacher.setTeacherId(rs.getInt("teacher_id"));
                teacher.setEmployeeId(rs.getString("employee_id"));
                teacher.setFirstName(rs.getString("first_name"));
                teacher.setLastName(rs.getString("last_name"));
                teacher.setSubject(rs.getString("subject"));
                teacher.setPhone(rs.getString("phone"));
                teacher.setEmail(rs.getString("email"));
                teacher.setSalary(rs.getBigDecimal("salary"));
                teacher.setHireDate(rs.getDate("hire_date").toLocalDate());
                teacher.setStatus(rs.getString("status"));
                teachers.add(teacher);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving teachers: " + e.getMessage());
        }
        return teachers;
    }
    
    public Teacher getTeacherById(int teacherId) {
        String sql = "SELECT * FROM teachers WHERE teacher_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, teacherId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Teacher teacher = new Teacher();
                teacher.setTeacherId(rs.getInt("teacher_id"));
                teacher.setEmployeeId(rs.getString("employee_id"));
                teacher.setFirstName(rs.getString("first_name"));
                teacher.setLastName(rs.getString("last_name"));
                teacher.setSubject(rs.getString("subject"));
                teacher.setPhone(rs.getString("phone"));
                teacher.setEmail(rs.getString("email"));
                teacher.setSalary(rs.getBigDecimal("salary"));
                teacher.setHireDate(rs.getDate("hire_date").toLocalDate());
                teacher.setStatus(rs.getString("status"));
                return teacher;
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving teacher: " + e.getMessage());
        }
        return null;
    }
}