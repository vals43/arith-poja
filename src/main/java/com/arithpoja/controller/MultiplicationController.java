package com.arithpoja.controller;

import com.arithpoja.service.MultiplicationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MultiplicationController {

    private final MultiplicationService service;

    public MultiplicationController(MultiplicationService service) {
        this.service = service;
    }

    @GetMapping("/mul")
    public Double mul(@RequestParam Double a, @RequestParam Double b) {
        return service.multiply(a, b);
    }
}
