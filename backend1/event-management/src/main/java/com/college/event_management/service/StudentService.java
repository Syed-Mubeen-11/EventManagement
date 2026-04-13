package com.college.event_management.service;

import com.college.event_management.model.Student;
import com.college.event_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    // Register new student
    public Student register(String name, String email, String password) {
        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setPassword(password);
        return studentRepository.save(student);
    }
    
    // Login student
    public Optional<Student> login(String email, String password) {
        return studentRepository.findByEmailAndPassword(email, password);
    }
    
    // Check if email exists
    public boolean isEmailExists(String email) {
        return studentRepository.existsByEmail(email);
    }
    
    // Find or create student (for simple flow)
    public Student findOrCreateStudent(String name, String email) {
        Optional<Student> existingStudent = studentRepository.findByEmail(email);
        
        if (existingStudent.isPresent()) {
            return existingStudent.get();
        } else {
            Student newStudent = new Student();
            newStudent.setName(name);
            newStudent.setEmail(email);
            newStudent.setPassword("default123"); // Default password for simple flow
            return studentRepository.save(newStudent);
        }
    }
    
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
}