package com.campus.health.model;

/**
 * Admin class extending User with administrator-specific functionality
 */
public class Admin extends User {
    private String employeeId;
    private String accessLevel;
    private boolean canManageUsers;
    private boolean canManageAppointments;
    
    public Admin() {
        super();
        this.role = "ADMIN";
        this.canManageUsers = true;
        this.canManageAppointments = true;
    }
    
    public Admin(String healthId, String password, String name, String email, String phone,
                 String employeeId, String accessLevel) {
        super(healthId, password, name, email, phone, "ADMIN");
        this.employeeId = employeeId;
        this.accessLevel = accessLevel;
        this.canManageUsers = true;
        this.canManageAppointments = true;
    }
    
    @Override
    public void displayDashboard() {
        System.out.println("\n=== ADMIN DASHBOARD ===");
        System.out.println("Welcome, " + name + " (Health ID: " + healthId + ")");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Access Level: " + accessLevel);
        System.out.println("\nAdministrator Options:");
        System.out.println("1. Manage User Accounts");
        System.out.println("2. View All Health Records");
        System.out.println("3. Add/Update Health Records");
        System.out.println("4. Manage Doctor Appointments");
        System.out.println("5. Approve Pending Appointments");
        System.out.println("6. Manage Doctor Schedules");
        System.out.println("7. Generate Health Reports");
        System.out.println("8. System Configuration");
        System.out.println("9. Chat with Health Counselor");
        System.out.println("10. Logout");
    }
    
    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public String getAccessLevel() { return accessLevel; }
    public void setAccessLevel(String accessLevel) { this.accessLevel = accessLevel; }
    
    public boolean isCanManageUsers() { return canManageUsers; }
    public void setCanManageUsers(boolean canManageUsers) { this.canManageUsers = canManageUsers; }
    
    public boolean isCanManageAppointments() { return canManageAppointments; }
    public void setCanManageAppointments(boolean canManageAppointments) { this.canManageAppointments = canManageAppointments; }
}