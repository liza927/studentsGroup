package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.StudentsDto;
import org.example.service.StudentsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentsController {
    private final StudentsService studentsService;

    @GetMapping
    public String getAllStudents(Model model){
        if(!model.containsAttribute("newStudent"))
            model.addAttribute("newStudent", new StudentsDto());

        model.addAttribute("students", studentsService.getAllStudents());
        return "students";
    }

    @PostMapping("/add")
    public String addStudents(@ModelAttribute("newStudent") @Valid StudentsDto studentsDto,
                              BindingResult bindingResult, Model model){

        if(bindingResult.hasErrors()){
            model.addAttribute("students", studentsService.getAllStudents());
            return "students";
        }

        studentsService.addStudents(studentsDto);
        return "redirect:/students";
    }

    @PostMapping("/delete/{studentId}")
    public String deleteStudents(@PathVariable("studentId") Long studentId){
        studentsService.deleteStudents(studentId);

        return "redirect:/students";
    }
}

