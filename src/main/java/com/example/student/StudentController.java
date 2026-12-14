package com.example.student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String name,
            @RequestParam String roll,
            @RequestParam String branch,
            Model model) {

        model.addAttribute("name", name);
        model.addAttribute("roll", roll);
        model.addAttribute("branch", branch);
        return "index";
    }
}
