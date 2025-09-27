package com.example.inventorybackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Backend API is running! Try /api/users";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}