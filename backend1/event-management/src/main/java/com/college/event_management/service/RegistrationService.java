package com.college.event_management.service;

import com.college.event_management.dto.ParticipantDTO;
import com.college.event_management.dto.RegistrationRequestDTO;
import com.college.event_management.model.Event;
import com.college.event_management.model.Registration;
import com.college.event_management.model.Student;
import com.college.event_management.repository.EventRepository;
import com.college.event_management.repository.RegistrationRepository;
import com.college.event_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RegistrationService {
    
    @Autowired
    private RegistrationRepository registrationRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private EventRepository eventRepository;
    
    @Autowired
    private EventService eventService;
    
    // Register a student for an event
    public String registerForEvent(RegistrationRequestDTO request) {
        // Get student and event
        Optional<Student> studentOpt = studentRepository.findById(request.getStudentId());
        Optional<Event> eventOpt = eventRepository.findById(request.getEventId());
        
        if (studentOpt.isEmpty()) {
            return "Student not found!";
        }
        
        if (eventOpt.isEmpty()) {
            return "Event not found!";
        }
        
        Student student = studentOpt.get();
        Event event = eventOpt.get();
        
        // Check if event is closed
        if (event.getStatus().equals("CLOSED") || event.getDate().isBefore(LocalDate.now())) {
            return "Event is already closed!";
        }
        
        // Check if already registered
        if (registrationRepository.existsByStudentAndEvent(student, event)) {
            return "Already registered for this event!";
        }
        
        // Create registration
        Registration registration = new Registration();
        registration.setStudent(student);
        registration.setEvent(event);
        
        registrationRepository.save(registration);
        
        // Simulate email (console log for now)
        System.out.println("📧 [EMAIL SIMULATION] Registration confirmation sent to: " + student.getEmail());
        System.out.println("   Subject: Registered for " + event.getTitle());
        
        return "Registration successful!";
    }
    
    // Get all events a student registered for
    public List<Event> getStudentEvents(Long studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            return List.of();
        }
        
        List<Registration> registrations = registrationRepository.findByStudent(studentOpt.get());
        return registrations.stream()
            .map(Registration::getEvent)
            .collect(Collectors.toList());
    }
    
    // Get all participants for an event
    public List<ParticipantDTO> getEventParticipants(Long eventId) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        if (eventOpt.isEmpty()) {
            return List.of();
        }
        
        List<Registration> registrations = registrationRepository.findRegistrationsWithStudentByEvent(eventOpt.get());
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        return registrations.stream()
            .map(reg -> new ParticipantDTO(
                reg.getStudent().getId(),
                reg.getStudent().getName(),
                reg.getStudent().getEmail(),
                reg.getRegisteredAt().format(formatter)
            ))
            .collect(Collectors.toList());
    }
    
    // Get participant count for an event
    public long getParticipantCount(Long eventId) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        if (eventOpt.isEmpty()) {
            return 0;
        }
        return registrationRepository.countByEvent(eventOpt.get());
    }
    
    // Check if student is registered for event
    public boolean isStudentRegistered(Long studentId, Long eventId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        
        if (studentOpt.isEmpty() || eventOpt.isEmpty()) {
            return false;
        }
        
        return registrationRepository.existsByStudentAndEvent(studentOpt.get(), eventOpt.get());
    }
}