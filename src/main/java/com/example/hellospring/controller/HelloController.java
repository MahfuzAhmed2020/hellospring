package com.example.hellospring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Simple GET API
    @GetMapping("/api/hello")
    public String sayHello() {
        return "Hello from Spring Boot!";
    }

    // Optional: Send custom name via query param
    @GetMapping("/api/hello-name")
    public String sayHelloName(String name) {
        if (name == null || name.isEmpty()) {
            name = "Guest";
        }
        return "Hello, " + name + "!";
    }
}