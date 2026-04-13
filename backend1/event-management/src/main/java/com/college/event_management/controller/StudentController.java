package com.college.event_management.controller;

import com.college.event_management.dto.StudentLoginDTO;
import com.college.event_management.dto.StudentRegisterDTO;
import com.college.event_management.model.Student;
import com.college.event_management.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    // Register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody StudentRegisterDTO registerDTO) {
        // Check if email already exists
        if (studentService.isEmailExists(registerDTO.getEmail())) {
            return ResponseEntity.badRequest().body("Email already registered!");
        }
        
        Student student = studentService.register(
            registerDTO.getName(),
            registerDTO.getEmail(),
            registerDTO.getPassword()
        );
        
        Map<String, Object> response = new HashMap<>();
        response.put("id", student.getId());
        response.put("name", student.getName());
        response.put("email", student.getEmail());
        response.put("message", "Registration successful!");
        
        return ResponseEntity.ok(response);
    }
    
    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody StudentLoginDTO loginDTO) {
        Optional<Student> student = studentService.login(loginDTO.getEmail(), loginDTO.getPassword());
        
        if (student.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("id", student.get().getId());
            response.put("name", student.get().getName());
            response.put("email", student.get().getEmail());
            response.put("message", "Login successful!");
            return ResponseEntity.ok(response);
        }
        
        return ResponseEntity.status(401).body("Invalid email or password!");
    }
    
    // Find or create (simple flow)
    @PostMapping("/find-or-create")
    public ResponseEntity<Student> findOrCreateStudent(
            @RequestParam String name,
            @RequestParam String email) {
        Student student = studentService.findOrCreateStudent(name, email);
        return ResponseEntity.ok(student);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }
        return ResponseEntity.status(404).body("Student not found");
    }
}