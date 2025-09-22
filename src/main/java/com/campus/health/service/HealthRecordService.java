package com.campus.health.service;

import com.campus.health.dao.DatabaseManager;
import com.campus.health.model.HealthRecord;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Service for managing health records with role-based access control
 */
public class HealthRecordService {
    private DatabaseManager dbManager;
    
    public HealthRecordService() {
        this.dbManager = DatabaseManager.getInstance();
    }
    
    public List<HealthRecord> getHealthRecordsByUser(String healthId) {
        List<HealthRecord> records = new ArrayList<>();
        String query = "SELECT * FROM health_records WHERE health_id = ? AND status = 'ACTIVE' ORDER BY record_date DESC";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, healthId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    HealthRecord record = createHealthRecordFromResultSet(rs);
                    records.add(record);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching health records: " + e.getMessage());
        }
        
        return records;
    }
    
    public List<HealthRecord> getAllHealthRecords() {
        List<HealthRecord> records = new ArrayList<>();
        String query = "SELECT * FROM health_records WHERE status = 'ACTIVE' ORDER BY record_date DESC";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    HealthRecord record = createHealthRecordFromResultSet(rs);
                    records.add(record);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all health records: " + e.getMessage());
        }
        
        return records;
    }
    
    public boolean addHealthRecord(HealthRecord record) {
        String query = "INSERT INTO health_records (health_id, record_date, record_type, diagnosis, treatment, medications, notes, doctor_name) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, record.getHealthId());
            stmt.setDate(2, Date.valueOf(record.getRecordDate()));
            stmt.setString(3, record.getRecordType());
            stmt.setString(4, record.getDiagnosis());
            stmt.setString(5, record.getTreatment());
            stmt.setString(6, record.getMedications());
            stmt.setString(7, record.getNotes());
            stmt.setString(8, record.getDoctorName());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding health record: " + e.getMessage());
            return false;
        }
    }
    
    private HealthRecord createHealthRecordFromResultSet(ResultSet rs) throws SQLException {
        HealthRecord record = new HealthRecord();
        record.setRecordId(rs.getInt("record_id"));
        record.setHealthId(rs.getString("health_id"));
        record.setRecordDate(rs.getDate("record_date").toLocalDate());
        record.setRecordType(rs.getString("record_type"));
        record.setDiagnosis(rs.getString("diagnosis"));
        record.setTreatment(rs.getString("treatment"));
        record.setMedications(rs.getString("medications"));
        record.setNotes(rs.getString("notes"));
        record.setDoctorName(rs.getString("doctor_name"));
        record.setStatus(rs.getString("status"));
        return record;
    }
}