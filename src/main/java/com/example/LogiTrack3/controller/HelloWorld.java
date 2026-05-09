package com.example.LogiTrack3.controller;

import com.example.LogiTrack3.service.Service1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {


    private final Service1 service1;


    public HelloWorld(Service1 service1) {
        this.service1 = service1;
    }

    @GetMapping("/hello")
    public String name() {

        return service1.getMessage();
    }

    @GetMapping("/hey")
    public String hey() {
        return "Hey spring 3";
    }
}