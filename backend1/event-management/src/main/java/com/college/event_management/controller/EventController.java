package com.college.event_management.controller;

import com.college.event_management.dto.EventRequestDTO;
import com.college.event_management.dto.EventResponseDTO;
import com.college.event_management.model.Event;
import com.college.event_management.service.EventService;
import com.college.event_management.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "http://localhost:5173") // Allow React frontend to connect
public class EventController {
    
    @Autowired
    private EventService eventService;
    
    @Autowired
    private RegistrationService registrationService;
    
    // Create a new event (Admin)
    @PostMapping
    public ResponseEntity<?> createEvent(@RequestBody EventRequestDTO eventRequest) {
        try {
            Event createdEvent = eventService.createEvent(eventRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdEvent);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Error creating event: " + e.getMessage());
        }
    }
    
    // Get all events
    @GetMapping
    public ResponseEntity<List<EventResponseDTO>> getAllEvents() {
        List<EventResponseDTO> events = eventService.getAllEvents();
        // Add participant count to each event
        for (EventResponseDTO event : events) {
            long count = registrationService.getParticipantCount(event.getId());
            event.setParticipantCount(count);
        }
        return ResponseEntity.ok(events);
    }
    
    // Get upcoming events only
    @GetMapping("/upcoming")
    public ResponseEntity<List<EventResponseDTO>> getUpcomingEvents() {
        List<EventResponseDTO> events = eventService.getUpcomingEvents();
        for (EventResponseDTO event : events) {
            long count = registrationService.getParticipantCount(event.getId());
            event.setParticipantCount(count);
        }
        return ResponseEntity.ok(events);
    }
    
    // Get event by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getEventById(@PathVariable Long id) {
        Optional<Event> event = eventService.getEventById(id);
        if (event.isPresent()) {
            return ResponseEntity.ok(event.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("Event not found with id: " + id);
    }
    
    // Get participants for an event
    @GetMapping("/{id}/participants")
    public ResponseEntity<?> getEventParticipants(@PathVariable Long id) {
        Optional<Event> event = eventService.getEventById(id);
        if (event.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Event not found!");
        }
        return ResponseEntity.ok(registrationService.getEventParticipants(id));
    }
    
    // Delete event (Admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable Long id) {
        boolean deleted = eventService.deleteEvent(id);
        if (deleted) {
            return ResponseEntity.ok("Event deleted successfully!");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("Event not found!");
    }
    
    // Update event statuses (can be called by scheduler or manually)
    @PostMapping("/update-statuses")
    public ResponseEntity<String> updateEventStatuses() {
        eventService.updateEventStatuses();
        return ResponseEntity.ok("Event statuses updated!");
    }
}