package com.arithpoja.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdditionServiceTest {

    private final AdditionService service = new AdditionService();

    @Test
    void shouldAddTwoPositiveNumbers() {
        assertEquals(15.0, service.add(10.0, 5.0));
    }

    @Test
    void shouldThrowWhenAnyNumberIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> service.add(-10.0, 5.0));
        assertThrows(IllegalArgumentException.class, () -> service.add(10.0, -5.0));
    }
}
