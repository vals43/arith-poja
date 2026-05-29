package com.arithpoja.service;

import org.springframework.stereotype.Service;

@Service
public class MultiplicationService {

    public Double multiply(Double a, Double b) {
        requirePositive(a, b);
        return a * b;
    }

    private void requirePositive(Double a, Double b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("All numbers must be positive");
        }
    }
}
