package com.studentservice.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Value("${message}")
    private String message;

    @Value("${company}")
    private String company;

    @GetMapping("/config")
    public String getConfig() {
        return message + " - " + company;
    }
}