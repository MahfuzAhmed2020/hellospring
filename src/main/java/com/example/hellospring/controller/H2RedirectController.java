package com.example.hellospring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class H2RedirectController {

    @GetMapping("/h2-console")
    public String redirectToConsole() {
        // Redirect to URL with trailing slash
        return "redirect:/h2-console/";
    }
}