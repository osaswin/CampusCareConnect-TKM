package com.campus.health.model;

import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;

/**
 * Doctor class representing doctors in the health monitoring system
 */
public class Doctor {
    private int doctorId;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    private String department;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean isAvailable;
    private List<String> availableDays;
    private int maxAppointmentsPerDay;
    
    public Doctor() {
        this.isAvailable = true;
        this.availableDays = new ArrayList<>();
        this.maxAppointmentsPerDay = 20; // Default limit
    }
    
    public Doctor(String name, String specialization, String email, String phone, 
                  String department, LocalTime startTime, LocalTime endTime) {
        this();
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.startTime = startTime;
        this.endTime = endTime;
        
        // Set default available days (Monday to Friday)
        this.availableDays.add("MONDAY");
        this.availableDays.add("TUESDAY");
        this.availableDays.add("WEDNESDAY");
        this.availableDays.add("THURSDAY");
        this.availableDays.add("FRIDAY");
    }
    
    public void displayDoctorInfo() {
        System.out.println("\n--- Doctor Information ---");
        System.out.println("Name: Dr. " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Available Time: " + startTime + " - " + endTime);
        System.out.println("Available Days: " + String.join(", ", availableDays));
        System.out.println("Status: " + (isAvailable ? "Available" : "Not Available"));
        System.out.println("Max Appointments/Day: " + maxAppointmentsPerDay);
    }
    
    // Getters and Setters
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    
    public List<String> getAvailableDays() { return availableDays; }
    public void setAvailableDays(List<String> availableDays) { this.availableDays = availableDays; }
    
    public int getMaxAppointmentsPerDay() { return maxAppointmentsPerDay; }
    public void setMaxAppointmentsPerDay(int maxAppointmentsPerDay) { this.maxAppointmentsPerDay = maxAppointmentsPerDay; }
}