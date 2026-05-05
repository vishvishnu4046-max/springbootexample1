package com.example.springbootexample1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdditionController {

    private final Addition addition;

    public AdditionController(Addition addition) {
        this.addition = addition;
    }

    // Example: http://localhost:8080/add?a=5&b=3
    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return addition.add(a, b);
    }
}