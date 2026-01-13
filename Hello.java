package com.example.Day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @GetMapping("/hello")
    public String hello() {

        return "This is the first line";
    }

    @GetMapping("/about")
    public String about() {

        return "This is the last line";
    }

    @GetMapping("/home")
    public String home() {

        return "Tell me about Yourself";
    }

}
