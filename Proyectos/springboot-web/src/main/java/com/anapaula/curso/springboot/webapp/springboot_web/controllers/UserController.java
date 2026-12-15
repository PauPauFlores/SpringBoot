package com.anapaula.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller; 

@Controller
public class UserController {
@GetMapping("/details")
public String details() {
    return "details";
}
}
