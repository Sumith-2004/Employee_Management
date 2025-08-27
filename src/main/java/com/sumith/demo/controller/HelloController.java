package com.sumith.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController //Since it is REST API we restcontroller
public class HelloController {
    @GetMapping("/")
    public String greet(){
        return  "Good Morning dued";
    }
}
