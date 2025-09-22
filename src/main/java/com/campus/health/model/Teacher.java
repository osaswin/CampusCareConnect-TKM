package com.campus.health.model;

/**
 * Teacher class extending User with teacher-specific functionality
 */
public class Teacher extends User {
    private String employeeId;
    private String department;
    private String position;
    private int experience;
    
    public Teacher() {
        super();
        this.role = "TEACHER";
    }
    
    public Teacher(String healthId, String password, String name, String email, String phone,
                   String employeeId, String department, String position, int experience) {
        super(healthId, password, name, email, phone, "TEACHER");
        this.employeeId = employeeId;
        this.department = department;
        this.position = position;
        this.experience = experience;
    }
    
    @Override
    public void displayDashboard() {
        System.out.println("\n=== TEACHER DASHBOARD ===");
        System.out.println("Welcome, " + name + " (Health ID: " + healthId + ")");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
        System.out.println("Position: " + position + " (" + experience + " years experience)");
        System.out.println("\nAvailable Options:");
        System.out.println("1. View My Health Records");
        System.out.println("2. Book Doctor Appointment");
        System.out.println("3. View My Appointments");
        System.out.println("4. Chat with Health Counselor");
        System.out.println("5. View Student Health Summary (Limited)");
        System.out.println("6. Update Profile");
        System.out.println("7. Logout");
    }
    
    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }
}