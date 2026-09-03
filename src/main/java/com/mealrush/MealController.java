package com.mealrush;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MealController {

    @GetMapping("/")
    public String home() {
        return "Welcome to MealRush!";
    }

    @GetMapping("/foods")
    public String foods() {
        return "Pizza, Burger, Biriyani, Fried Rice";
    }
    @GetMapping("/about")
    public String about() {
        return "Welcome to MealRush - Online Food Delivery Application";
    }
}