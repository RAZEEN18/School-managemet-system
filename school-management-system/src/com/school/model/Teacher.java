package com.school.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Teacher {
    private int teacherId;
    private String employeeId;
    private String firstName;
    private String lastName;
    private String subject;
    private String phone;
    private String email;
    private BigDecimal salary;
    private LocalDate hireDate;
    private String status;
    
    public Teacher() {}
    
    public Teacher(String employeeId, String firstName, String lastName, String subject,
                   String phone, String email, BigDecimal salary) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.subject = subject;
        this.phone = phone;
        this.email = email;
        this.salary = salary;
        this.hireDate = LocalDate.now();
        this.status = "Active";
    }
    
    public int getTeacherId() { return teacherId; }
    public void setTeacherId(int teacherId) { this.teacherId = teacherId; }
    
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return employeeId + " - " + firstName + " " + lastName + " (" + subject + ")";
    }
}