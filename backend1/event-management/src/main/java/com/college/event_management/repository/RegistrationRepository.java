// package com.college.event_management.repository;

// import com.college.event_management.model.Registration;
// import com.college.event_management.model.Student;
// import com.college.event_management.model.Event;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;
// import java.util.List;
// import java.util.Optional;

// @Repository
// public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    
//     List<Registration> findByStudent(Student student);
    
//     List<Registration> findByEvent(Event event);
    
//     // CRITICAL: This method is needed for certificate
//     Optional<Registration> findByStudentAndEvent(Student student, Event event);
    
//     boolean existsByStudentAndEvent(Student student, Event event);
    
//     long countByEvent(Event event);
// }

package com.college.event_management.repository;

import com.college.event_management.model.Registration;
import com.college.event_management.model.Student;
import com.college.event_management.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    
    List<Registration> findByStudent(Student student);
    
    List<Registration> findByEvent(Event event);
    
    Optional<Registration> findByStudentAndEvent(Student student, Event event);
    
    boolean existsByStudentAndEvent(Student student, Event event);
    
    long countByEvent(Event event);
    
    @Query("SELECT r FROM Registration r JOIN FETCH r.student WHERE r.event = :event")
    List<Registration> findRegistrationsWithStudentByEvent(@Param("event") Event event);
}