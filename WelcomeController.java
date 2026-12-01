
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot Development";
    }

    @GetMapping("/about")
    public String about() {
        return "My name is Kavya. I am a B.Tech CSE (Data Science) student. I am interested in Java and Full Stack Development.";
    }
}
