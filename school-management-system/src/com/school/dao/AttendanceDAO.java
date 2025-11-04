package com.school.dao;

import com.school.model.Attendance;
import com.school.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {
    
    public boolean markAttendance(Attendance attendance) {
        String sql = "INSERT INTO attendance (student_id, class_id, attendance_date, status, remarks) VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE status = ?, remarks = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, attendance.getStudentId());
            stmt.setInt(2, attendance.getClassId());
            stmt.setDate(3, Date.valueOf(attendance.getAttendanceDate()));
            stmt.setString(4, attendance.getStatus());
            stmt.setString(5, attendance.getRemarks());
            stmt.setString(6, attendance.getStatus());
            stmt.setString(7, attendance.getRemarks());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error marking attendance: " + e.getMessage());
            return false;
        }
    }
    
    public List<Attendance> getAttendanceByDate(LocalDate date) {
        List<Attendance> attendanceList = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE attendance_date = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(rs.getInt("attendance_id"));
                attendance.setStudentId(rs.getInt("student_id"));
                attendance.setClassId(rs.getInt("class_id"));
                attendance.setAttendanceDate(rs.getDate("attendance_date").toLocalDate());
                attendance.setStatus(rs.getString("status"));
                attendance.setRemarks(rs.getString("remarks"));
                attendanceList.add(attendance);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving attendance: " + e.getMessage());
        }
        return attendanceList;
    }
    
    public List<Attendance> getStudentAttendance(int studentId, LocalDate startDate, LocalDate endDate) {
        List<Attendance> attendanceList = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE student_id = ? AND attendance_date BETWEEN ? AND ? ORDER BY attendance_date";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, studentId);
            stmt.setDate(2, Date.valueOf(startDate));
            stmt.setDate(3, Date.valueOf(endDate));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(rs.getInt("attendance_id"));
                attendance.setStudentId(rs.getInt("student_id"));
                attendance.setClassId(rs.getInt("class_id"));
                attendance.setAttendanceDate(rs.getDate("attendance_date").toLocalDate());
                attendance.setStatus(rs.getString("status"));
                attendance.setRemarks(rs.getString("remarks"));
                attendanceList.add(attendance);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving student attendance: " + e.getMessage());
        }
        return attendanceList;
    }
    
    public double getAttendancePercentage(int studentId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT COUNT(*) as total, SUM(CASE WHEN status = 'Present' THEN 1 ELSE 0 END) as present FROM attendance WHERE student_id = ? AND attendance_date BETWEEN ? AND ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, studentId);
            stmt.setDate(2, Date.valueOf(startDate));
            stmt.setDate(3, Date.valueOf(endDate));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                int total = rs.getInt("total");
                int present = rs.getInt("present");
                return total > 0 ? (present * 100.0 / total) : 0.0;
            }
        } catch (SQLException e) {
            System.err.println("Error calculating attendance percentage: " + e.getMessage());
        }
        return 0.0;
    }
}