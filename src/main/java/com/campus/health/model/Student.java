package com.campus.health.model;

/**
 * Student class extending User with student-specific functionality
 */
public class Student extends User {
    private String studentId;
    private String program;
    private int year;
    private String department;
    
    public Student() {
        super();
        this.role = "STUDENT";
    }
    
    public Student(String healthId, String password, String name, String email, String phone,
                   String studentId, String program, int year, String department) {
        super(healthId, password, name, email, phone, "STUDENT");
        this.studentId = studentId;
        this.program = program;
        this.year = year;
        this.department = department;
    }
    
    @Override
    public void displayDashboard() {
        System.out.println("\n=== STUDENT DASHBOARD ===");
        System.out.println("Welcome, " + name + " (Health ID: " + healthId + ")");
        System.out.println("Student ID: " + studentId);
        System.out.println("Program: " + program + " (Year " + year + ")");
        System.out.println("Department: " + department);
        System.out.println("\nAvailable Options:");
        System.out.println("1. View My Health Records");
        System.out.println("2. Book Doctor Appointment");
        System.out.println("3. View My Appointments");
        System.out.println("4. Chat with Health Counselor");
        System.out.println("5. Update Profile");
        System.out.println("6. Logout");
    }
    
    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    
    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }
    
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}