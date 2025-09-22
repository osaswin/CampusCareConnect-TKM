package com.campus.health.service;

import com.campus.health.dao.DatabaseManager;
import com.campus.health.model.Appointment;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Service for managing doctor appointments
 */
public class AppointmentService {
    private DatabaseManager dbManager;
    
    public AppointmentService() {
        this.dbManager = DatabaseManager.getInstance();
    }
    
    public List<Appointment> getAppointmentsByUser(String healthId) {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT * FROM appointments WHERE health_id = ? ORDER BY appointment_date DESC, appointment_time DESC";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, healthId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = createAppointmentFromResultSet(rs);
                    appointments.add(appointment);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching user appointments: " + e.getMessage());
        }
        
        return appointments;
    }
    
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT * FROM appointments ORDER BY appointment_date DESC, appointment_time DESC";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = createAppointmentFromResultSet(rs);
                    appointments.add(appointment);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all appointments: " + e.getMessage());
        }
        
        return appointments;
    }
    
    public List<Appointment> getPendingAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT * FROM appointments WHERE status = 'REQUESTED' ORDER BY created_at ASC";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = createAppointmentFromResultSet(rs);
                    appointments.add(appointment);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching pending appointments: " + e.getMessage());
        }
        
        return appointments;
    }
    
    public boolean bookAppointment(Appointment appointment) {
        String query = "INSERT INTO appointments (health_id, doctor_id, appointment_date, appointment_time, reason) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, appointment.getHealthId());
            stmt.setInt(2, appointment.getDoctorId());
            stmt.setDate(3, Date.valueOf(appointment.getAppointmentDate()));
            stmt.setString(4, appointment.getAppointmentTime().toString());
            stmt.setString(5, appointment.getReason());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error booking appointment: " + e.getMessage());
            return false;
        }
    }
    
    public boolean approveAppointment(int appointmentId) {
        String query = "UPDATE appointments SET status = 'APPROVED', updated_at = CURRENT_TIMESTAMP WHERE appointment_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, appointmentId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error approving appointment: " + e.getMessage());
            return false;
        }
    }
    
    public boolean cancelAppointment(int appointmentId) {
        String query = "UPDATE appointments SET status = 'CANCELLED', updated_at = CURRENT_TIMESTAMP WHERE appointment_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, appointmentId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error cancelling appointment: " + e.getMessage());
            return false;
        }
    }
    
    private Appointment createAppointmentFromResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(rs.getInt("appointment_id"));
        appointment.setHealthId(rs.getString("health_id"));
        appointment.setDoctorId(rs.getInt("doctor_id"));
        appointment.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
        appointment.setAppointmentTime(LocalTime.parse(rs.getString("appointment_time")));
        appointment.setReason(rs.getString("reason"));
        appointment.setStatus(rs.getString("status"));
        appointment.setNotes(rs.getString("notes"));
        return appointment;
    }
}