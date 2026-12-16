package com.anapaula.curso.springboot.webapp.springboot_web.models;

public class User {
    public User(String name){
        this.name = name;
    }
 public String name;

 public String getName() {
    return name;
 }

 public void setName(String name) {
    this.name = name;
 }
}
