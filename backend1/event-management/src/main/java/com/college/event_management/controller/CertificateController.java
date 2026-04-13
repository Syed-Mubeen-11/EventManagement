// package com.college.event_management.controller;

// import com.college.event_management.model.Event;
// import com.college.event_management.model.Registration;
// import com.college.event_management.model.Student;
// import com.college.event_management.repository.EventRepository;
// import com.college.event_management.repository.RegistrationRepository;
// import com.college.event_management.repository.StudentRepository;
// import com.itextpdf.text.*;
// import com.itextpdf.text.pdf.PdfPCell;
// import com.itextpdf.text.pdf.PdfPTable;
// import com.itextpdf.text.pdf.PdfWriter;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.io.ByteArrayOutputStream;
// import java.time.format.DateTimeFormatter;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.Optional;

// @RestController
// @RequestMapping("/api/certificate")
// @CrossOrigin(origins = "http://localhost:5173")
// public class CertificateController {

//     @Autowired
//     private RegistrationRepository registrationRepository;
    
//     @Autowired
//     private StudentRepository studentRepository;
    
//     @Autowired
//     private EventRepository eventRepository;

//     // Generate certificate for a specific registration
//     @GetMapping("/generate/{registrationId}")
//     public ResponseEntity<byte[]> generateCertificate(@PathVariable Long registrationId) {
//         try {
//             Optional<Registration> registrationOpt = registrationRepository.findById(registrationId);
            
//             if (registrationOpt.isEmpty()) {
//                 return ResponseEntity.notFound().build();
//             }
            
//             Registration registration = registrationOpt.get();
//             Student student = registration.getStudent();
//             Event event = registration.getEvent();
            
//             // Create PDF document
//             ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
//             Document document = new Document(PageSize.A4);
//             PdfWriter.getInstance(document, outputStream);
            
//             document.open();
            
//             // Add border
//             PdfPTable borderTable = new PdfPTable(1);
//             borderTable.setWidthPercentage(95);
//             PdfPCell borderCell = new PdfPCell();
//             borderCell.setBorder(Rectangle.BOX);
//             borderCell.setPadding(30);
            
//             // Certificate content
//             PdfPTable contentTable = new PdfPTable(1);
//             contentTable.setWidthPercentage(100);
            
//             // Title
//             Font titleFont = new Font(Font.FontFamily.HELVETICA, 36, Font.BOLD, new BaseColor(0, 51, 102));
//             PdfPCell titleCell = new PdfPCell(new Phrase("CERTIFICATE OF PARTICIPATION", titleFont));
//             titleCell.setBorder(Rectangle.NO_BORDER);
//             titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//             titleCell.setPaddingBottom(30);
//             contentTable.addCell(titleCell);
            
//             // Subtitle
//             Font subtitleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.NORMAL, new BaseColor(100, 100, 100));
//             PdfPCell subtitleCell = new PdfPCell(new Phrase("This certificate is proudly presented to", subtitleFont));
//             subtitleCell.setBorder(Rectangle.NO_BORDER);
//             subtitleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//             subtitleCell.setPaddingBottom(20);
//             contentTable.addCell(subtitleCell);
            
//             // Student Name
//             Font nameFont = new Font(Font.FontFamily.HELVETICA, 32, Font.BOLD, new BaseColor(0, 102, 51));
//             PdfPCell nameCell = new PdfPCell(new Phrase(student.getName(), nameFont));
//             nameCell.setBorder(Rectangle.NO_BORDER);
//             nameCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//             nameCell.setPaddingBottom(20);
//             contentTable.addCell(nameCell);
            
//             // Achievement text
//             Font textFont = new Font(Font.FontFamily.HELVETICA, 16, Font.NORMAL);
//             PdfPCell textCell = new PdfPCell(new Phrase(
//                 "For successfully participating in the event", textFont));
//             textCell.setBorder(Rectangle.NO_BORDER);
//             textCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//             textCell.setPaddingBottom(15);
//             contentTable.addCell(textCell);
            
//             // Event Name
//             Font eventFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, new BaseColor(204, 102, 0));
//             PdfPCell eventCell = new PdfPCell(new Phrase(event.getTitle(), eventFont));
//             eventCell.setBorder(Rectangle.NO_BORDER);
//             eventCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//             eventCell.setPaddingBottom(15);
//             contentTable.addCell(eventCell);
            
//             // Event Details
//             Font detailsFont = new Font(Font.FontFamily.HELVETICA, 14, Font.NORMAL);
//             PdfPCell detailsCell = new PdfPCell(new Phrase(
//                 "Held on " + event.getDate() + " at " + event.getVenue(), detailsFont));
//             detailsCell.setBorder(Rectangle.NO_BORDER);
//             detailsCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//             detailsCell.setPaddingBottom(30);
//             contentTable.addCell(detailsCell);
            
//             // Footer
//             Font footerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.ITALIC);
//             PdfPCell footerCell = new PdfPCell(new Phrase(
//                 "Issued on: " + registration.getRegisteredAt().format(DateTimeFormatter.ofPattern("dd MMM yyyy")), 
//                 footerFont));
//             footerCell.setBorder(Rectangle.NO_BORDER);
//             footerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//             footerCell.setPaddingTop(30);
//             contentTable.addCell(footerCell);
            
//             borderCell.addElement(contentTable);
//             borderTable.addCell(borderCell);
//             document.add(borderTable);
            
//             document.close();
            
//             // Set response headers
//             HttpHeaders headers = new HttpHeaders();
//             headers.setContentType(MediaType.APPLICATION_PDF);
//             headers.setContentDispositionFormData("attachment", 
//                 "Certificate_" + student.getName() + "_" + event.getTitle() + ".pdf");
            
//             return new ResponseEntity<>(outputStream.toByteArray(), headers, HttpStatus.OK);
            
//         } catch (Exception e) {
//             e.printStackTrace();
//             return ResponseEntity.internalServerError().build();
//         }
//     }
    
//     // Get all registrations for a student (for certificate download list)
//     @GetMapping("/student/{studentId}/registrations")
//     public ResponseEntity<?> getStudentRegistrationsWithDetails(@PathVariable Long studentId) {
//         Optional<Student> studentOpt = studentRepository.findById(studentId);
//         if (studentOpt.isEmpty()) {
//             return ResponseEntity.notFound().build();
//         }
        
//         List<Registration> registrations = registrationRepository.findByStudent(studentOpt.get());
        
//         // Create a simplified response with eventId and registrationId
//         List<Map<String, Object>> response = registrations.stream().map(reg -> {
//             Map<String, Object> map = new HashMap<>();
//             map.put("registrationId", reg.getId());
//             map.put("eventId", reg.getEvent().getId());
//             map.put("eventTitle", reg.getEvent().getTitle());
//             return map;
//         }).toList();
        
//         return ResponseEntity.ok(response);
//     }
    
//     // Get registration ID for a specific student and event (NEW ENDPOINT)
//     @GetMapping("/get-registration-id")
//     public ResponseEntity<?> getRegistrationId(
//             @RequestParam Long studentId,
//             @RequestParam Long eventId) {
        
//         Optional<Student> studentOpt = studentRepository.findById(studentId);
//         Optional<Event> eventOpt = eventRepository.findById(eventId);
        
//         if (studentOpt.isEmpty()) {
//             return ResponseEntity.badRequest().body("Student not found");
//         }
        
//         if (eventOpt.isEmpty()) {
//             return ResponseEntity.badRequest().body("Event not found");
//         }
        
//         Optional<Registration> registration = registrationRepository.findByStudentAndEvent(studentOpt.get(), eventOpt.get());
        
//         if (registration.isPresent()) {
//             Map<String, Object> response = new HashMap<>();
//             response.put("registrationId", registration.get().getId());
//             response.put("studentId", studentId);
//             response.put("eventId", eventId);
//             return ResponseEntity.ok(response);
//         }
        
//         return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Registration not found");
//     }
// }

package com.college.event_management.controller;

import com.college.event_management.model.Event;
import com.college.event_management.model.Registration;
import com.college.event_management.model.Student;
import com.college.event_management.repository.EventRepository;
import com.college.event_management.repository.RegistrationRepository;
import com.college.event_management.repository.StudentRepository;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/certificate")
@CrossOrigin(origins = "http://localhost:5173")
public class CertificateController {

    @Autowired
    private RegistrationRepository registrationRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private EventRepository eventRepository;

    // 1. Get Registration ID by studentId and eventId
    @GetMapping("/get-registration-id")
    public ResponseEntity<?> getRegistrationId(
            @RequestParam Long studentId,
            @RequestParam Long eventId) {
        
        try {
            Optional<Student> studentOpt = studentRepository.findById(studentId);
            Optional<Event> eventOpt = eventRepository.findById(eventId);
            
            if (studentOpt.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Student not found"));
            }
            
            if (eventOpt.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Event not found"));
            }
            
            Optional<Registration> registration = registrationRepository.findByStudentAndEvent(studentOpt.get(), eventOpt.get());
            
            if (registration.isPresent()) {
                Map<String, Object> response = new HashMap<>();
                response.put("registrationId", registration.get().getId());
                response.put("success", true);
                return ResponseEntity.ok(response);
            }
            
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Registration not found. Please register for this event first."));
                
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
        }
    }
    
    // 2. Generate Certificate PDF
    @GetMapping("/generate/{registrationId}")
    public ResponseEntity<byte[]> generateCertificate(@PathVariable Long registrationId) {
        try {
            Optional<Registration> registrationOpt = registrationRepository.findById(registrationId);
            
            if (registrationOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            
            Registration registration = registrationOpt.get();
            Student student = registration.getStudent();
            Event event = registration.getEvent();
            
            // Create PDF
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, outputStream);
            document.open();
            
            // Certificate Border
            PdfPTable outerTable = new PdfPTable(1);
            outerTable.setWidthPercentage(90);
            PdfPCell outerCell = new PdfPCell();
            outerCell.setBorder(Rectangle.BOX);
            outerCell.setPadding(40);
            
            // Content Table
            PdfPTable contentTable = new PdfPTable(1);
            contentTable.setWidthPercentage(100);
            
            // Title
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 28, Font.BOLD, new BaseColor(0, 51, 102));
            PdfPCell titleCell = new PdfPCell(new Phrase("CERTIFICATE OF PARTICIPATION", titleFont));
            titleCell.setBorder(Rectangle.NO_BORDER);
            titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            titleCell.setPaddingBottom(40);
            contentTable.addCell(titleCell);
            
            // Present to
            Font presentFont = new Font(Font.FontFamily.HELVETICA, 16, Font.NORMAL);
            PdfPCell presentCell = new PdfPCell(new Phrase("This certificate is proudly presented to", presentFont));
            presentCell.setBorder(Rectangle.NO_BORDER);
            presentCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            presentCell.setPaddingBottom(20);
            contentTable.addCell(presentCell);
            
            // Student Name
            Font nameFont = new Font(Font.FontFamily.HELVETICA, 32, Font.BOLD, new BaseColor(0, 102, 51));
            PdfPCell nameCell = new PdfPCell(new Phrase(student.getName(), nameFont));
            nameCell.setBorder(Rectangle.NO_BORDER);
            nameCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            nameCell.setPaddingBottom(20);
            contentTable.addCell(nameCell);
            
            // For participating in
            Font forFont = new Font(Font.FontFamily.HELVETICA, 14, Font.NORMAL);
            PdfPCell forCell = new PdfPCell(new Phrase("for successfully participating in", forFont));
            forCell.setBorder(Rectangle.NO_BORDER);
            forCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            forCell.setPaddingBottom(15);
            contentTable.addCell(forCell);
            
            // Event Name
            Font eventFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, new BaseColor(204, 102, 0));
            PdfPCell eventCell = new PdfPCell(new Phrase(event.getTitle(), eventFont));
            eventCell.setBorder(Rectangle.NO_BORDER);
            eventCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            eventCell.setPaddingBottom(15);
            contentTable.addCell(eventCell);
            
            // Event Details
            Font detailFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);
            PdfPCell detailCell = new PdfPCell(new Phrase(
                "Held on " + event.getDate() + " at " + event.getVenue(), detailFont));
            detailCell.setBorder(Rectangle.NO_BORDER);
            detailCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            detailCell.setPaddingBottom(30);
            contentTable.addCell(detailCell);
            
            // Issue Date
            Font issueFont = new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC);
            PdfPCell issueCell = new PdfPCell(new Phrase(
                "Issued on: " + registration.getRegisteredAt().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")), 
                issueFont));
            issueCell.setBorder(Rectangle.NO_BORDER);
            issueCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            contentTable.addCell(issueCell);
            
            outerCell.addElement(contentTable);
            outerTable.addCell(outerCell);
            document.add(outerTable);
            document.close();
            
            // Return PDF
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", 
                "Certificate_" + student.getName() + "_" + event.getTitle() + ".pdf");
            
            return new ResponseEntity<>(outputStream.toByteArray(), headers, HttpStatus.OK);
            
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}