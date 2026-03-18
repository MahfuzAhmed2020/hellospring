package com.example.hellospring.service;

import com.example.hellospring.model.Student;
import com.example.hellospring.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final Logger logger = LoggerFactory.getLogger(StudentService.class);
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student registerStudent(Student student) {
        Student saved = repository.save(student);
        logger.info("New student registered: {}", saved);
        return saved;
    }


    public Student getStudentById(Long id) {
    return repository.findById(id).orElse(null);
}

public Student updateStudent(Long id, Student updatedStudent) {
    Student existing = repository.findById(id).orElse(null);
    if (existing != null) {
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        return repository.save(existing);
    }
    return null;
}

public void deleteStudent(Long id) {
    repository.deleteById(id);
}
}