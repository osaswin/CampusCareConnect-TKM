package com.campus.health;

import com.campus.health.service.*;
import com.campus.health.model.*;
import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 * Main application class for Campus Health Monitoring System
 */
public class CampusHealthApp {
    private static Scanner scanner = new Scanner(System.in);
    private static AuthService authService = new AuthService();
    private static HealthRecordService healthRecordService = new HealthRecordService();
    private static AppointmentService appointmentService = new AppointmentService();
    private static DoctorService doctorService = new DoctorService();
    private static User currentUser = null;
    
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("    CAMPUS HEALTH MONITORING SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("Welcome to the Campus Health Management System!");
        System.out.println("This system provides comprehensive health monitoring");
        System.out.println("and appointment management for students, teachers, and staff.");
        System.out.println();
        
        while (true) {
            if (currentUser == null) {
                if (!showLoginMenu()) {
                    break;
                }
            } else {
                showUserDashboard();
            }
        }
        
        System.out.println("Thank you for using Campus Health Monitoring System!");
        System.out.println("Stay healthy and take care!");
        scanner.close();
    }
    
    private static boolean showLoginMenu() {
        System.out.println("\n=== LOGIN MENU ===");
        System.out.println("1. Login");
        System.out.println("2. View System Information");
        System.out.println("3. Exit");
        System.out.print("Please select an option (1-3): ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    return handleLogin();
                case 2:
                    showSystemInfo();
                    return true;
                case 3:
                    return false;
                default:
                    System.out.println("Invalid option. Please try again.");
                    return true;
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return true;
        }
    }
    
    private static boolean handleLogin() {
        System.out.println("\n=== USER LOGIN ===");
        System.out.print("Enter Health ID: ");
        String healthId = scanner.nextLine().trim();
        
        if (healthId.isEmpty()) {
            System.out.println("Health ID cannot be empty.");
            return true;
        }
        
        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();
        
        if (password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return true;
        }
        
        currentUser = authService.authenticate(healthId, password);
        
        if (currentUser != null) {
            System.out.println("\\nLogin successful! Welcome, " + currentUser.getName());
            return true;
        } else {
            System.out.println("\\nInvalid credentials. Please check your Health ID and password.");
            System.out.println("\\nSample Login Credentials:");
            System.out.println("Student: Health ID = STU001, Password = password123");
            System.out.println("Teacher: Health ID = TCH001, Password = password123");
            System.out.println("Admin: Health ID = ADM001, Password = admin123");
            return true;
        }
    }
    
    private static void showUserDashboard() {
        currentUser.displayDashboard();
        
        System.out.print("\\nPlease select an option: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            handleUserMenuChoice(choice);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
    
    private static void handleUserMenuChoice(int choice) {
        String role = currentUser.getRole();
        
        switch (role) {
            case "STUDENT":
            case "TEACHER":
                handleStudentTeacherMenu(choice);
                break;
            case "ADMIN":
                handleAdminMenu(choice);
                break;
        }
    }
    
    private static void handleStudentTeacherMenu(int choice) {
        switch (choice) {
            case 1:
                viewMyHealthRecords();
                break;
            case 2:
                bookDoctorAppointment();
                break;
            case 3:
                viewMyAppointments();
                break;
            case 4:
                startHealthCounselor();
                break;
            case 5:
                updateProfile();
                break;
            case 6:
                currentUser = null;
                System.out.println("Logged out successfully.");
                break;
            case 7: // Only for teachers
                if ("TEACHER".equals(currentUser.getRole())) {
                    currentUser = null;
                    System.out.println("Logged out successfully.");
                }
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private static void handleAdminMenu(int choice) {
        switch (choice) {
            case 1:
                manageUserAccounts();
                break;
            case 2:
                viewAllHealthRecords();
                break;
            case 3:
                addUpdateHealthRecords();
                break;
            case 4:
                manageDoctorAppointments();
                break;
            case 5:
                approvePendingAppointments();
                break;
            case 6:
                manageDoctorSchedules();
                break;
            case 7:
                generateHealthReports();
                break;
            case 8:
                systemConfiguration();
                break;
            case 9:
                startHealthCounselor();
                break;
            case 10:
                currentUser = null;
                System.out.println("Logged out successfully.");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private static void showSystemInfo() {
        System.out.println("\\n=== SYSTEM INFORMATION ===");
        System.out.println("Campus Health Monitoring System v1.0");
        System.out.println("Features:");
        System.out.println("• Role-based User Authentication (Student, Teacher, Admin)");
        System.out.println("• Health Records Management");
        System.out.println("• Doctor Appointment Booking System");
        System.out.println("• AI Health Counselor Chat");
        System.out.println("• Secure Database Storage");
        System.out.println("\\nFor technical support, contact IT Services.");
    }
    
    // Placeholder implementations for menu options
    private static void viewMyHealthRecords() {
        System.out.println("\\n=== MY HEALTH RECORDS ===");
        System.out.println("Health records for: " + currentUser.getName());
        
        List<HealthRecord> records = healthRecordService.getHealthRecordsByUser(currentUser.getHealthId());
        
        if (records.isEmpty()) {
            System.out.println("No health records found.");
        } else {
            System.out.println("Found " + records.size() + " record(s):\\n");
            for (HealthRecord record : records) {
                record.displayRecord();
            }
        }
        waitForUser();
    }
    
    private static void bookDoctorAppointment() {
        System.out.println("\\n=== BOOK DOCTOR APPOINTMENT ===");
        
        List<Doctor> doctors = doctorService.getAllDoctors();
        
        if (doctors.isEmpty()) {
            System.out.println("No doctors available at this time.");
            waitForUser();
            return;
        }
        
        System.out.println("Available Doctors:");
        for (int i = 0; i < doctors.size(); i++) {
            System.out.println((i + 1) + ". Dr. " + doctors.get(i).getName() + " - " + doctors.get(i).getSpecialization());
            System.out.println("   Available: " + doctors.get(i).getStartTime() + " - " + doctors.get(i).getEndTime());
        }
        
        System.out.print("\\nSelect a doctor (1-" + doctors.size() + "): ");
        try {
            int choice = Integer.parseInt(scanner.nextLine()) - 1;
            
            if (choice >= 0 && choice < doctors.size()) {
                Doctor selectedDoctor = doctors.get(choice);
                
                System.out.print("Enter appointment date (YYYY-MM-DD): ");
                String dateStr = scanner.nextLine();
                LocalDate appointmentDate = LocalDate.parse(dateStr);
                
                System.out.print("Enter preferred time (HH:MM): ");
                String timeStr = scanner.nextLine();
                LocalTime appointmentTime = LocalTime.parse(timeStr);
                
                System.out.print("Enter reason for visit: ");
                String reason = scanner.nextLine();
                
                Appointment appointment = new Appointment(
                    currentUser.getHealthId(),
                    selectedDoctor.getDoctorId(),
                    appointmentDate,
                    appointmentTime,
                    reason
                );
                
                if (appointmentService.bookAppointment(appointment)) {
                    System.out.println("\\nAppointment booked successfully!");
                    System.out.println("Your appointment with Dr. " + selectedDoctor.getName() + " is pending approval.");
                } else {
                    System.out.println("\\nFailed to book appointment. Please try again.");
                }
            } else {
                System.out.println("Invalid selection.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
        }
        
        waitForUser();
    }
    
    private static void viewMyAppointments() {
        System.out.println("\\n=== MY APPOINTMENTS ===");
        System.out.println("Appointments for: " + currentUser.getName());
        
        List<Appointment> appointments = appointmentService.getAppointmentsByUser(currentUser.getHealthId());
        
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            System.out.println("Found " + appointments.size() + " appointment(s):\\n");
            for (Appointment appointment : appointments) {
                appointment.displayAppointment();
                // Get doctor info
                Doctor doctor = doctorService.getDoctorById(appointment.getDoctorId());
                if (doctor != null) {
                    System.out.println("Doctor: Dr. " + doctor.getName() + " (" + doctor.getSpecialization() + ")");
                }
                System.out.println();
            }
        }
        waitForUser();
    }
    
    private static void startHealthCounselor() {
        Chatbot chatbot = new Chatbot();
        chatbot.startChat();
        
        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();
            
            if (input.toLowerCase().contains("exit") || input.toLowerCase().contains("bye")) {
                System.out.println("Counselor: " + chatbot.getResponse(input));
                break;
            }
            
            System.out.println("Counselor: " + chatbot.getResponse(input));
        }
    }
    
    private static void updateProfile() {
        System.out.println("\\n=== UPDATE PROFILE ===");
        System.out.println("Profile update interface for: " + currentUser.getName());
        System.out.println("(Implementation: Allow users to update their profile information)");
        waitForUser();
    }
    
    // Admin-specific methods
    private static void manageUserAccounts() {
        System.out.println("\\n=== MANAGE USER ACCOUNTS ===");
        System.out.println("User account management interface");
        System.out.println("(Implementation: Add, edit, deactivate user accounts)");
        waitForUser();
    }
    
    private static void viewAllHealthRecords() {
        System.out.println("\\n=== ALL HEALTH RECORDS ===");
        System.out.println("Displaying all health records (Admin view)");
        
        List<HealthRecord> records = healthRecordService.getAllHealthRecords();
        
        if (records.isEmpty()) {
            System.out.println("No health records found.");
        } else {
            System.out.println("Found " + records.size() + " record(s):\\n");
            for (HealthRecord record : records) {
                record.displayRecord();
                System.out.println();
            }
        }
        waitForUser();
    }
    
    private static void addUpdateHealthRecords() {
        System.out.println("\\n=== ADD/UPDATE HEALTH RECORDS ===");
        System.out.println("Health record management interface");
        System.out.println("(Implementation: Add new or update existing health records)");
        waitForUser();
    }
    
    private static void manageDoctorAppointments() {
        System.out.println("\\n=== MANAGE DOCTOR APPOINTMENTS ===");
        System.out.println("Appointment management interface");
        System.out.println("(Implementation: View and manage all appointments)");
        waitForUser();
    }
    
    private static void approvePendingAppointments() {
        System.out.println("\\n=== APPROVE PENDING APPOINTMENTS ===");
        System.out.println("Pending appointments approval interface");
        
        List<Appointment> pendingAppointments = appointmentService.getPendingAppointments();
        
        if (pendingAppointments.isEmpty()) {
            System.out.println("No pending appointments found.");
        } else {
            System.out.println("Found " + pendingAppointments.size() + " pending appointment(s):\\n");
            
            for (Appointment appointment : pendingAppointments) {
                appointment.displayAppointment();
                Doctor doctor = doctorService.getDoctorById(appointment.getDoctorId());
                if (doctor != null) {
                    System.out.println("Doctor: Dr. " + doctor.getName() + " (" + doctor.getSpecialization() + ")");
                }
                
                System.out.print("\\nApprove this appointment? (y/n/s to skip): ");
                String response = scanner.nextLine().trim().toLowerCase();
                
                if (response.equals("y") || response.equals("yes")) {
                    if (appointmentService.approveAppointment(appointment.getAppointmentId())) {
                        System.out.println("Appointment approved successfully!");
                    } else {
                        System.out.println("Failed to approve appointment.");
                    }
                } else if (response.equals("n") || response.equals("no")) {
                    if (appointmentService.cancelAppointment(appointment.getAppointmentId())) {
                        System.out.println("Appointment cancelled.");
                    } else {
                        System.out.println("Failed to cancel appointment.");
                    }
                }
                System.out.println();
            }
        }
        waitForUser();
    }
    
    private static void manageDoctorSchedules() {
        System.out.println("\\n=== MANAGE DOCTOR SCHEDULES ===");
        System.out.println("Doctor schedule management interface");
        System.out.println("(Implementation: Manage doctor availability and schedules)");
        waitForUser();
    }
    
    private static void generateHealthReports() {
        System.out.println("\\n=== GENERATE HEALTH REPORTS ===");
        System.out.println("Health report generation interface");
        System.out.println("(Implementation: Generate various health statistics and reports)");
        waitForUser();
    }
    
    private static void systemConfiguration() {
        System.out.println("\\n=== SYSTEM CONFIGURATION ===");
        System.out.println("System settings and configuration");
        System.out.println("(Implementation: Configure system settings and parameters)");
        waitForUser();
    }
    
    private static void waitForUser() {
        System.out.println("\\nPress Enter to continue...");
        scanner.nextLine();
    }
}