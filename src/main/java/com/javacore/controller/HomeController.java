package com.javacore.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/api/")
    public String index() {
        return "Welcome to the home page!";
    }
}
