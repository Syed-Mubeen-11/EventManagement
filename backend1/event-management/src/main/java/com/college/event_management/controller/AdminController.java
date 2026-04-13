package com.college.event_management.controller;

import com.college.event_management.dto.AdminLoginDTO;
import com.college.event_management.model.Admin;
import com.college.event_management.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AdminLoginDTO loginDTO) {
        Optional<Admin> admin = adminService.login(loginDTO.getUsername(), loginDTO.getPassword());
        
        if (admin.isPresent()) {
            return ResponseEntity.ok("Login successful");
        }
        return ResponseEntity.status(401).body("Invalid username or password");
    }
    
    @PostMapping("/setup-default")
    public ResponseEntity<String> setupDefaultAdmin() {
        adminService.createDefaultAdmin();
        return ResponseEntity.ok("Default admin created - Username: admin, Password: admin123");
    }
}