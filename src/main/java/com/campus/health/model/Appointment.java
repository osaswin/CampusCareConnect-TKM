package com.campus.health.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

/**
 * Appointment class representing doctor appointments in the system
 */
public class Appointment {
    private int appointmentId;
    private String healthId;
    private int doctorId;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String reason;
    private String status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Status constants
    public static final String STATUS_REQUESTED = "REQUESTED";
    public static final String STATUS_APPROVED = "APPROVED";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    
    public Appointment() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = STATUS_REQUESTED;
    }
    
    public Appointment(String healthId, int doctorId, LocalDate appointmentDate, 
                      LocalTime appointmentTime, String reason) {
        this();
        this.healthId = healthId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason = reason;
    }
    
    public void displayAppointment() {
        System.out.println("\n--- Appointment #" + appointmentId + " ---");
        System.out.println("Patient Health ID: " + healthId);
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Date: " + appointmentDate);
        System.out.println("Time: " + appointmentTime);
        System.out.println("Reason: " + reason);
        System.out.println("Status: " + status);
        if (notes != null && !notes.trim().isEmpty()) {
            System.out.println("Notes: " + notes);
        }
        System.out.println("Created: " + createdAt);
    }
    
    public boolean isPending() {
        return STATUS_REQUESTED.equals(this.status);
    }
    
    public boolean isApproved() {
        return STATUS_APPROVED.equals(this.status);
    }
    
    public void approve() {
        this.status = STATUS_APPROVED;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void complete() {
        this.status = STATUS_COMPLETED;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void cancel() {
        this.status = STATUS_CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
    
    public String getHealthId() { return healthId; }
    public void setHealthId(String healthId) { this.healthId = healthId; }
    
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(LocalDate appointmentDate) { this.appointmentDate = appointmentDate; }
    
    public LocalTime getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(LocalTime appointmentTime) { this.appointmentTime = appointmentTime; }
    
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; this.updatedAt = LocalDateTime.now(); }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}