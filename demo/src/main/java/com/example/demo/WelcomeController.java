package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/welcome")
    public String welcome() {
        return studentService.getWelcomeMessage();
    }
}
