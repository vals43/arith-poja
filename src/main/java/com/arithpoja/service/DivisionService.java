package com.arithpoja.service;

import org.springframework.stereotype.Service;

@Service
public class DivisionService {

    public Double divide(Double a, Double b) {
        requirePositive(a, b);
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        return a / b;
    }

    private void requirePositive(Double a, Double b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("All numbers must be positive");
        }
    }
}
