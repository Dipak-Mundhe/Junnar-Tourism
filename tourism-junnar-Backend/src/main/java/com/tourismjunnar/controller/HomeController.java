package com.tourismjunnar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController {
    
    @GetMapping("/tour")
    public String tour() {
        return "✅ Junnar tour  Successfully Completed!";
    }
    
    @GetMapping("/")
    public String welcome() {
        return """
                Welcome to Junnar-tourism! """;
    }
}