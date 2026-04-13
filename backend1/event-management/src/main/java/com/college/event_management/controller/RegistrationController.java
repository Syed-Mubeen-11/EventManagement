package com.college.event_management.controller;

import com.college.event_management.dto.RegistrationRequestDTO;
import com.college.event_management.model.Event;
import com.college.event_management.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "http://localhost:5173") // Allow React frontend to connect
public class RegistrationController {
    
    @Autowired
    private RegistrationService registrationService;
    
    // Register for an event
    @PostMapping("/register")
    public ResponseEntity<String> registerForEvent(@RequestBody RegistrationRequestDTO request) {
        String result = registrationService.registerForEvent(request);
        if (result.equals("Registration successful!")) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().body(result);
    }
    
    // Get all events a student registered for
    @GetMapping("/student/{studentId}/events")
    public ResponseEntity<List<Event>> getStudentEvents(@PathVariable Long studentId) {
        List<Event> events = registrationService.getStudentEvents(studentId);
        return ResponseEntity.ok(events);
    }
    
    // Check if student is registered for an event
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkRegistration(
            @RequestParam Long studentId,
            @RequestParam Long eventId) {
        boolean isRegistered = registrationService.isStudentRegistered(studentId, eventId);
        return ResponseEntity.ok(isRegistered);
    }
    
    // Get participant count for an event
    @GetMapping("/events/{eventId}/count")
    public ResponseEntity<Long> getParticipantCount(@PathVariable Long eventId) {
        long count = registrationService.getParticipantCount(eventId);
        return ResponseEntity.ok(count);
    }
}