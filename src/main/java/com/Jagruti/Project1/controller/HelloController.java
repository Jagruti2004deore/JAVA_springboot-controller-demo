package com.Jagruti.Project1.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    List<String> users = new ArrayList<>();

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot 👋";
    }

    @GetMapping("/users")
    public List<String> getUsers() {
        return users;
    }

    @PostMapping("/users")
    public String addUser(@RequestBody String name) {
        users.add(name);
        return "User added: " + name;
    }
}
