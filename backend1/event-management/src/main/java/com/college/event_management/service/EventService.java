package com.college.event_management.service;

import com.college.event_management.dto.EventRequestDTO;
import com.college.event_management.dto.EventResponseDTO;
import com.college.event_management.model.Event;
import com.college.event_management.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EventService {
    
    @Autowired
    private EventRepository eventRepository;
    
    // Create a new event
    public Event createEvent(EventRequestDTO eventRequest) {
        Event event = new Event();
        event.setTitle(eventRequest.getTitle());
        event.setDate(eventRequest.getDate());
        event.setVenue(eventRequest.getVenue());
        event.setDescription(eventRequest.getDescription());
        event.setStatus(eventRequest.getDate().isBefore(LocalDate.now()) ? "CLOSED" : "UPCOMING");
        
        return eventRepository.save(event);
    }
    
    // Get all events
    public List<EventResponseDTO> getAllEvents() {
        List<Event> events = eventRepository.findAll();
        return events.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    // Get all upcoming events
    public List<EventResponseDTO> getUpcomingEvents() {
        List<Event> events = eventRepository.findAllUpcomingEvents();
        return events.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    // Get event by ID
    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }
    
    // Delete event
    public boolean deleteEvent(Long id) {
        if (eventRepository.existsById(id)) {
            eventRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Update event status based on date
    public void updateEventStatuses() {
        List<Event> events = eventRepository.findAll();
        for (Event event : events) {
            if (event.getDate().isBefore(LocalDate.now())) {
                event.setStatus("CLOSED");
                eventRepository.save(event);
            }
        }
    }
    
    // Convert Event to EventResponseDTO
    private EventResponseDTO convertToDTO(Event event) {
        return new EventResponseDTO(
            event.getId(),
            event.getTitle(),
            event.getDate(),
            event.getVenue(),
            event.getDescription(),
            event.getStatus(),
            0L  // Participant count will be set separately
        );
    }
}