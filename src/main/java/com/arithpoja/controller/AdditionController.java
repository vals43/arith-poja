package com.arithpoja.controller;

import com.arithpoja.service.AdditionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AdditionController {

    private final AdditionService service;

    public AdditionController(AdditionService service) {
        this.service = service;
    }

    @GetMapping("/add")
    public Double add(@RequestParam Double a, @RequestParam Double b) {
        return service.add(a, b);
    }
}
