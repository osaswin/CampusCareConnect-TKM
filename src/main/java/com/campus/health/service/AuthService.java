package com.campus.health.service;

import com.campus.health.dao.DatabaseManager;
import com.campus.health.model.*;
import java.sql.*;

/**
 * Authentication service for user login and validation
 */
public class AuthService {
    private DatabaseManager dbManager;
    
    public AuthService() {
        this.dbManager = DatabaseManager.getInstance();
    }
    
    public User authenticate(String healthId, String password) {
        String query = "SELECT * FROM users WHERE health_id = ? AND password = ? AND is_active = 1";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, healthId);
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return createUserFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Authentication error: " + e.getMessage());
        }
        
        return null;
    }
    
    private User createUserFromResultSet(ResultSet rs) throws SQLException {
        String role = rs.getString("role");
        User user = null;
        
        switch (role) {
            case "STUDENT":
                user = new Student();
                ((Student) user).setStudentId(rs.getString("student_id"));
                ((Student) user).setProgram(rs.getString("program"));
                ((Student) user).setYear(rs.getInt("year"));
                ((Student) user).setDepartment(rs.getString("department"));
                break;
                
            case "TEACHER":
                user = new Teacher();
                ((Teacher) user).setEmployeeId(rs.getString("employee_id"));
                ((Teacher) user).setDepartment(rs.getString("department"));
                ((Teacher) user).setPosition(rs.getString("position"));
                ((Teacher) user).setExperience(rs.getInt("experience"));
                break;
                
            case "ADMIN":
                user = new Admin();
                ((Admin) user).setEmployeeId(rs.getString("employee_id"));
                ((Admin) user).setAccessLevel(rs.getString("access_level"));
                break;
        }
        
        if (user != null) {
            user.setHealthId(rs.getString("health_id"));
            user.setPassword(rs.getString("password"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPhone(rs.getString("phone"));
            user.setRole(rs.getString("role"));
            user.setActive(rs.getBoolean("is_active"));
        }
        
        return user;
    }
}