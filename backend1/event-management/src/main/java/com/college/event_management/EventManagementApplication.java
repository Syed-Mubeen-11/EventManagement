package com.college.event_management;

import com.college.event_management.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventManagementApplication implements CommandLineRunner {
    
    @Autowired
    private AdminService adminService;
    
    public static void main(String[] args) {
        SpringApplication.run(EventManagementApplication.class, args);
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Create default admin when application starts
        adminService.createDefaultAdmin();
        System.out.println("✅ Default admin created - Username: admin, Password: admin123");
    }
}