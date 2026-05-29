package com.arithpoja.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MultiplicationServiceTest {

    private final MultiplicationService service = new MultiplicationService();

    @Test
    void shouldMultiplyTwoPositiveNumbers() {
        assertEquals(50.0, service.multiply(10.0, 5.0));
    }

    @Test
    void shouldThrowWhenAnyNumberIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> service.multiply(-10.0, 5.0));
        assertThrows(IllegalArgumentException.class, () -> service.multiply(10.0, -5.0));
    }

    @Test
    void shouldMultiplyByZero() {
        assertEquals(0.0, service.multiply(10.0, 0.0));
    }
}
