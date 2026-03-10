package com.cloudfideproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductsController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }
}
