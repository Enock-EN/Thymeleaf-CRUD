package com.code_translator.thymeleaf_crud.controller;

import com.code_translator.thymeleaf_crud.model.Student;
import com.code_translator.thymeleaf_crud.service.StudentService;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

           // 1. Make the service final (Better security and performance)
        private final StudentService service;

        // 2. Use Constructor Injection instead of @Autowired on the field
        public StudentController(StudentService service) {
            this.service = service;
        }

    // Display the list of all students
    @GetMapping("/")
    public String viewHomePage(Model model) {
        List<Student> listStudents = service.listAll();
        model.addAttribute("listStudents", listStudents);
        return "index";
    }

    // Show the form to create a new student
    @GetMapping("/new")
    public String showNewForm(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        return "add_student";
    }

    // Process saving the student to the database
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        service.save(student);
        return "redirect:/";
    }

    // Show the form to edit an existing student
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable() Long id, Model model) {
        Student student = service.get(id);
        model.addAttribute("student", student);
        return "edit_student";
    }

    // Delete a student and return to the home page
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable() Long id) {
        service.delete(id);
        return "redirect:/";
    }

}