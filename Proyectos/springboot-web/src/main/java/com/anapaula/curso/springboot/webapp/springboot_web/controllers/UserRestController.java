package com.anapaula.curso.springboot.webapp.springboot_web.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anapaula.curso.springboot.webapp.springboot_web.models.User;

@RestController
//ruta primaria
@RequestMapping("/api")
public class UserRestController {
//ruta secundaria
// se puede usar GetMapping o RequestMapping 
//@RequestMapping("/details", method=RequestMethod.GET)

@GetMapping("/details") 
//podemos usar un model o un mapping para mostrar los datos o model
// con mapping : public String details(Map<String, Object> model) 
public Map<String, Object> details() {
    User user = new User("Ana");
    Map<String, Object> body = new HashMap<>();
    //model.put(key:"name" , "value":"Ana");
    body.put("user", user);
    return body;
}
}

