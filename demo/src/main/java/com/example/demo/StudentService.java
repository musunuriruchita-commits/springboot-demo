package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public String getWelcomeMessage() {
        return "Welcome to the Student Portal!";
    }
}
