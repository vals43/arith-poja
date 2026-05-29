package com.arithpoja.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubtractionServiceTest {

    private final SubtractionService service = new SubtractionService();

    @Test
    void shouldSubtractTwoPositiveNumbers() {
        assertEquals(5.0, service.subtract(10.0, 5.0));
    }

    @Test
    void shouldThrowWhenAnyNumberIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> service.subtract(-10.0, 5.0));
        assertThrows(IllegalArgumentException.class, () -> service.subtract(10.0, -5.0));
    }
}
