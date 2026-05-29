package com.arithpoja.controller;

import com.arithpoja.service.DivisionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DivisionController {

    private final DivisionService service;

    public DivisionController(DivisionService service) {
        this.service = service;
    }

    @GetMapping("/div")
    public Double div(@RequestParam Double a, @RequestParam Double b) {
        return service.divide(a, b);
    }
}
