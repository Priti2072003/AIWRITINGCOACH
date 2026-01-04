package com.aiwritingcoach.controller;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller
public class HomeController {
    @GetMapping("/")
    @ResponseBody
    public String homepage(){
        return " Ai Writing Coach backend is working!";
    }
}
