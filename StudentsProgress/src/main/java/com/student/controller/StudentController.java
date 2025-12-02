package com.student.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.student.entity.Student;
import com.student.repository.StudentRepo;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepo repo;
    
    @GetMapping("/manage")
    public String manageStudents() {
        return "manage-students";
    }
    
    @GetMapping("/view/{id}")
    public String viewStudent(@PathVariable Long id, Model model) {
        Student student = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        model.addAttribute("student", student);
        return "view-student";
    }

    // List all students
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", repo.findAll());
        return "view-students";
    }

    // Add student form
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    // Save student
    @PostMapping("/save")
    public String saveStudent(Student student) {
        repo.save(student);
        return "redirect:/students";
    }

    // Edit student form
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttrs) {
        Optional<Student> studentOpt = repo.findById(id);
        if (studentOpt.isPresent()) {
            model.addAttribute("student", studentOpt.get());
            return "update-student";
        } else {
            // Redirect back to student list with error message
            redirectAttrs.addFlashAttribute("errorMessage", "Student not found with ID: " + id);
            return "redirect:/students";
        }
    }


    // Update student
    @PostMapping("/update")
    public String updateStudent(Student student) {
        repo.save(student);
        return "redirect:/students";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/students";
    }
    
    
}