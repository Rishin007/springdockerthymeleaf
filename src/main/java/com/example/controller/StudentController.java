package com.example.controller;

import com.example.entity.Student;
import com.example.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller

@AllArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @GetMapping
    public ModelAndView getMyStudents() {
        ModelAndView mav = new ModelAndView("list-students");
        mav.addObject("mystudents", studentService.findAllStudents());
        return mav;
    }


}
