package com.campus.health.dao;

import java.sql.*;
import java.time.LocalTime;

/**
 * Database manager for SQLite operations
 */
public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:campus_health.db";
    private static DatabaseManager instance;
    
    private DatabaseManager() {
        initializeDatabase();
    }
    
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }
    
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
    
    private void initializeDatabase() {
        try (Connection conn = getConnection()) {
            createTables(conn);
            insertSampleData(conn);
            System.out.println("Database initialized successfully!");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
    
    private void createTables(Connection conn) throws SQLException {
        String[] createTableQueries = {
            // Users table
            """
            CREATE TABLE IF NOT EXISTS users (
                health_id TEXT PRIMARY KEY,
                password TEXT NOT NULL,
                name TEXT NOT NULL,
                email TEXT UNIQUE,
                phone TEXT,
                role TEXT NOT NULL,
                student_id TEXT,
                employee_id TEXT,
                program TEXT,
                year INTEGER,
                department TEXT,
                position TEXT,
                experience INTEGER,
                access_level TEXT,
                is_active BOOLEAN DEFAULT 1,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """,
            
            // Health records table
            """
            CREATE TABLE IF NOT EXISTS health_records (
                record_id INTEGER PRIMARY KEY AUTOINCREMENT,
                health_id TEXT NOT NULL,
                record_date DATE NOT NULL,
                record_type TEXT NOT NULL,
                diagnosis TEXT,
                treatment TEXT,
                medications TEXT,
                notes TEXT,
                doctor_name TEXT,
                status TEXT DEFAULT 'ACTIVE',
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (health_id) REFERENCES users(health_id)
            )
            """,
            
            // Doctors table
            """
            CREATE TABLE IF NOT EXISTS doctors (
                doctor_id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                specialization TEXT NOT NULL,
                email TEXT UNIQUE,
                phone TEXT,
                department TEXT,
                start_time TEXT,
                end_time TEXT,
                available_days TEXT,
                is_available BOOLEAN DEFAULT 1,
                max_appointments_per_day INTEGER DEFAULT 20
            )
            """,
            
            // Appointments table
            """
            CREATE TABLE IF NOT EXISTS appointments (
                appointment_id INTEGER PRIMARY KEY AUTOINCREMENT,
                health_id TEXT NOT NULL,
                doctor_id INTEGER NOT NULL,
                appointment_date DATE NOT NULL,
                appointment_time TEXT NOT NULL,
                reason TEXT,
                status TEXT DEFAULT 'REQUESTED',
                notes TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (health_id) REFERENCES users(health_id),
                FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
            )
            """
        };
        
        for (String query : createTableQueries) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(query);
            }
        }
    }
    
    private void insertSampleData(Connection conn) throws SQLException {
        // Check if sample data already exists
        String checkQuery = "SELECT COUNT(*) FROM users";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkQuery)) {
            if (rs.next() && rs.getInt(1) > 0) {
                return; // Sample data already exists
            }
        }
        
        // Insert sample users
        String[] sampleUsers = {
            "INSERT INTO users (health_id, password, name, email, phone, role, student_id, program, year, department) VALUES " +
            "('STU001', 'password123', 'Alice Johnson', 'alice.johnson@campus.edu', '555-0101', 'STUDENT', 'S001', 'Computer Science', 3, 'Engineering')",
            
            "INSERT INTO users (health_id, password, name, email, phone, role, employee_id, department, position, experience) VALUES " +
            "('TCH001', 'password123', 'Prof. Bob Smith', 'bob.smith@campus.edu', '555-0201', 'TEACHER', 'T001', 'Mathematics', 'Professor', 15)",
            
            "INSERT INTO users (health_id, password, name, email, phone, role, employee_id, access_level) VALUES " +
            "('ADM001', 'admin123', 'Dr. Carol Davis', 'carol.davis@campus.edu', '555-0301', 'ADMIN', 'A001', 'FULL_ACCESS')"
        };
        
        // Insert sample doctors
        String[] sampleDoctors = {
            "INSERT INTO doctors (name, specialization, email, phone, department, start_time, end_time, available_days) VALUES " +
            "('Dr. Sarah Wilson', 'General Medicine', 'sarah.wilson@campus.edu', '555-0401', 'Health Center', '09:00', '17:00', 'MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY')",
            
            "INSERT INTO doctors (name, specialization, email, phone, department, start_time, end_time, available_days) VALUES " +
            "('Dr. Michael Brown', 'Mental Health', 'michael.brown@campus.edu', '555-0402', 'Counseling Center', '10:00', '16:00', 'MONDAY,WEDNESDAY,FRIDAY')"
        };
        
        // Execute insert statements
        for (String query : sampleUsers) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(query);
            }
        }
        
        for (String query : sampleDoctors) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(query);
            }
        }
        
        System.out.println("Sample data inserted successfully!");
    }
}