package com.arithpoja.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DivisionServiceTest {

    private final DivisionService service = new DivisionService();

    @Test
    void shouldDivideTwoPositiveNumbers() {
        assertEquals(2.0, service.divide(10.0, 5.0));
    }

    @Test
    void shouldThrowWhenAnyNumberIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> service.divide(-10.0, 5.0));
        assertThrows(IllegalArgumentException.class, () -> service.divide(10.0, -5.0));
    }

    @Test
    void shouldThrowWhenDividingByZero() {
        assertThrows(IllegalArgumentException.class, () -> service.divide(10.0, 0.0));
    }
}
