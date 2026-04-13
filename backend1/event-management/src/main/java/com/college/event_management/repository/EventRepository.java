package com.college.event_management.repository;

import com.college.event_management.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    
    // Find all upcoming events
    List<Event> findByDateAfterAndStatus(LocalDate date, String status);
    
    // Find events by status
    List<Event> findByStatus(String status);
    
    // Custom query: Get all upcoming events
    @Query("SELECT e FROM Event e WHERE e.date >= CURRENT_DATE ORDER BY e.date ASC")
    List<Event> findAllUpcomingEvents();
    
    // Get future events
    List<Event> findByDateAfter(LocalDate date);
}