package com.school.model;

public class SchoolClass {
    private int classId;
    private String className;
    private String section;
    private int classTeacherId;
    private int capacity;
    
    public SchoolClass() {}
    
    public SchoolClass(String className, String section, int classTeacherId, int capacity) {
        this.className = className;
        this.section = section;
        this.classTeacherId = classTeacherId;
        this.capacity = capacity;
    }
    
    public int getClassId() { return classId; }
    public void setClassId(int classId) { this.classId = classId; }
    
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    
    public int getClassTeacherId() { return classTeacherId; }
    public void setClassTeacherId(int classTeacherId) { this.classTeacherId = classTeacherId; }
    
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    
    @Override
    public String toString() {
        return className + " - " + section;
    }
}