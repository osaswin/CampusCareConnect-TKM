package com.campus.health.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * HealthRecord class representing health records for users
 */
public class HealthRecord {
    private int recordId;
    private String healthId;
    private LocalDate recordDate;
    private String recordType;
    private String diagnosis;
    private String treatment;
    private String medications;
    private String notes;
    private String doctorName;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public HealthRecord() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = "ACTIVE";
    }
    
    public HealthRecord(String healthId, LocalDate recordDate, String recordType, 
                       String diagnosis, String treatment, String medications, 
                       String notes, String doctorName) {
        this();
        this.healthId = healthId;
        this.recordDate = recordDate;
        this.recordType = recordType;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.medications = medications;
        this.notes = notes;
        this.doctorName = doctorName;
    }
    
    public void displayRecord() {
        System.out.println("\n--- Health Record #" + recordId + " ---");
        System.out.println("Date: " + recordDate);
        System.out.println("Type: " + recordType);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Treatment: " + treatment);
        if (medications != null && !medications.trim().isEmpty()) {
            System.out.println("Medications: " + medications);
        }
        if (notes != null && !notes.trim().isEmpty()) {
            System.out.println("Notes: " + notes);
        }
        System.out.println("Doctor: " + doctorName);
        System.out.println("Status: " + status);
    }
    
    // Getters and Setters
    public int getRecordId() { return recordId; }
    public void setRecordId(int recordId) { this.recordId = recordId; }
    
    public String getHealthId() { return healthId; }
    public void setHealthId(String healthId) { this.healthId = healthId; }
    
    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
    
    public String getRecordType() { return recordType; }
    public void setRecordType(String recordType) { this.recordType = recordType; }
    
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    
    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }
    
    public String getMedications() { return medications; }
    public void setMedications(String medications) { this.medications = medications; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}