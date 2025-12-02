package com.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.student.entity.Student;
import com.student.repository.StudentRepo;

@Controller
@RequestMapping("/student")
public class StudentLoginController {

    @Autowired
    private StudentRepo repo;

    // Show login form
    @GetMapping("/login")
    public String loginPage(@RequestParam(value="error", required=false) String error, Model model) {
        if (error != null) {
            model.addAttribute("errorMessage", "Invalid student email");
        }
        return "student-login";
    }

    // Process login
    @PostMapping("/login")
    public String login(@RequestParam String email, Model model) {
        Student student = repo.findAll().stream()
                .filter(s -> s.getEmail().equals(email))
                .findFirst()
                .orElse(null);
        if (student != null) {
            model.addAttribute("student", student);
            return "student-home";
        } else {
            model.addAttribute("errorMessage", "Invalid student email");
            return "student-login";
        }
    }

    // Optional: student home directly
    @GetMapping("/home")
    public String homePage(@RequestParam Long id, Model model) {
        Student student = repo.findById(id).orElse(null);
        model.addAttribute("student", student);
        return "student-home";
    }
}

