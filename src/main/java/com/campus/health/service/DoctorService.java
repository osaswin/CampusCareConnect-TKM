package com.campus.health.service;

import com.campus.health.dao.DatabaseManager;
import com.campus.health.model.Doctor;
import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

/**
 * Service for managing doctor information and availability
 */
public class DoctorService {
    private DatabaseManager dbManager;
    
    public DoctorService() {
        this.dbManager = DatabaseManager.getInstance();
    }
    
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String query = "SELECT * FROM doctors WHERE is_available = 1 ORDER BY name";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Doctor doctor = createDoctorFromResultSet(rs);
                    doctors.add(doctor);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching doctors: " + e.getMessage());
        }
        
        return doctors;
    }
    
    public Doctor getDoctorById(int doctorId) {
        String query = "SELECT * FROM doctors WHERE doctor_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, doctorId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return createDoctorFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching doctor: " + e.getMessage());
        }
        
        return null;
    }
    
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        List<Doctor> doctors = new ArrayList<>();
        String query = "SELECT * FROM doctors WHERE specialization LIKE ? AND is_available = 1 ORDER BY name";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, "%" + specialization + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Doctor doctor = createDoctorFromResultSet(rs);
                    doctors.add(doctor);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching doctors by specialization: " + e.getMessage());
        }
        
        return doctors;
    }
    
    public boolean addDoctor(Doctor doctor) {
        String query = "INSERT INTO doctors (name, specialization, email, phone, department, start_time, end_time, available_days, max_appointments_per_day) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, doctor.getName());
            stmt.setString(2, doctor.getSpecialization());
            stmt.setString(3, doctor.getEmail());
            stmt.setString(4, doctor.getPhone());
            stmt.setString(5, doctor.getDepartment());
            stmt.setString(6, doctor.getStartTime().toString());
            stmt.setString(7, doctor.getEndTime().toString());
            stmt.setString(8, String.join(",", doctor.getAvailableDays()));
            stmt.setInt(9, doctor.getMaxAppointmentsPerDay());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding doctor: " + e.getMessage());
            return false;
        }
    }
    
    private Doctor createDoctorFromResultSet(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setDoctorId(rs.getInt("doctor_id"));
        doctor.setName(rs.getString("name"));
        doctor.setSpecialization(rs.getString("specialization"));
        doctor.setEmail(rs.getString("email"));
        doctor.setPhone(rs.getString("phone"));
        doctor.setDepartment(rs.getString("department"));
        doctor.setStartTime(LocalTime.parse(rs.getString("start_time")));
        doctor.setEndTime(LocalTime.parse(rs.getString("end_time")));
        doctor.setAvailable(rs.getBoolean("is_available"));
        doctor.setMaxAppointmentsPerDay(rs.getInt("max_appointments_per_day"));
        
        String availableDays = rs.getString("available_days");
        if (availableDays != null && !availableDays.trim().isEmpty()) {
            doctor.setAvailableDays(Arrays.asList(availableDays.split(",")));
        }
        
        return doctor;
    }
}