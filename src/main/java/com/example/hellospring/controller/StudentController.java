package com.example.hellospring.controller;

import com.example.hellospring.model.Student;
import com.example.hellospring.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // UI: Show registration form
    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("students", service.getAllStudents());
        return "register";
    }
    
    // UI: Form submit
    @PostMapping("/register")
    public String registerStudent(Student student) {
        service.registerStudent(student);
        return "redirect:/";
    }

    // REST API: Get all students
    @ResponseBody
    @GetMapping("/api/students")
    public List<Student> getStudents() {
        return service.getAllStudents();
    }

    // REST API: Add student via POST
    @ResponseBody
    @PostMapping("/api/students")
    public Student createStudent(@RequestBody Student student) {
        return service.registerStudent(student);
    }

    // REST API: Get student by ID
@ResponseBody
@GetMapping("/api/students/{id}")
public Student getStudentById(@PathVariable Long id) {
    return service.getStudentById(id);
}

// REST API: Update student
@ResponseBody
@PutMapping("/api/students/{id}")
public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
    return service.updateStudent(id, student);
}

// REST API: Delete student
@ResponseBody
@DeleteMapping("/api/students/{id}")
public void deleteStudent(@PathVariable Long id) {
    service.deleteStudent(id);
}

// UI: Delete student by row button
@PostMapping("/delete/{id}")
public String deleteStudentFromUi(@PathVariable Long id) {
    service.deleteStudent(id);
    return "redirect:/";
}

}