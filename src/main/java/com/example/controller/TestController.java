package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import java.util.Date;

@Controller
public class TestController {

    //its a Handler Method
    @GetMapping("/datetime/{n}")
    public ModelAndView demo(@PathVariable String n){
        ModelAndView mv = new ModelAndView("display"); // View Name
        //mv.setViewName("display");
        mv.addObject("munsi", new Date());
        mv.addObject("mesi", n.toUpperCase());
        return mv;
    }
}
