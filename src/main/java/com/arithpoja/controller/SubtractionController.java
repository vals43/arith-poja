package com.arithpoja.controller;

import com.arithpoja.service.SubtractionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SubtractionController {

    private final SubtractionService service;

    public SubtractionController(SubtractionService service) {
        this.service = service;
    }

    @GetMapping("/sub")
    public Double sub(@RequestParam Double a, @RequestParam Double b) {
        return service.subtract(a, b);
    }
}
