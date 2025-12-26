package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.calciService;

@Controller
@RequestMapping("/api")
public class calciController {

    @Autowired
    private calciService calciService;

    @GetMapping("/")
    public String calculator() {
        return "calculator"; // single page
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam double num1,
            @RequestParam double num2,
            @RequestParam String operation,
            Model model) {

        try {
            double result = switch (operation) {
                case "add" -> calciService.add(num1, num2);
                case "sub" -> calciService.subtract(num1, num2);
                case "mul" -> calciService.multiply(num1, num2);
                case "div" -> calciService.divide(num1, num2);
                default -> throw new IllegalArgumentException("Invalid operation");
            };

            model.addAttribute("result", result);

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operation", operation);

        return "calculator"; // ALWAYS same page
    }
}
