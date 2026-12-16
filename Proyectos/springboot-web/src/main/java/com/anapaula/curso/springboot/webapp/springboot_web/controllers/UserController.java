package com.anapaula.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.anapaula.curso.springboot.webapp.springboot_web.models.User; 

@Controller
public class UserController {
@GetMapping("/details")
//podemos usar un model o un mapping para mostrar los datos o model
// con mapping : public String details(Map<String, Object> model) 
public String details(Model model) {
     User user = new User("Ana");
    //model.put(key:"name" , "value":"Ana");
    model.addAttribute("user",user);
    return "details";
}
}
