package com.arithpoja.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AdditionController.class)
class AdditionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private com.arithpoja.service.AdditionService service;

    @Test
    void shouldAddAndReturnResult() throws Exception {
        when(service.add(anyDouble(), anyDouble())).thenReturn(15.0);

        mockMvc.perform(get("/api/add").param("a", "10").param("b", "5"))
                .andExpect(status().isOk())
                .andExpect(content().string("15.0"));
    }

    @Test
    void shouldReturn400WhenServiceThrows() throws Exception {
        when(service.add(anyDouble(), anyDouble()))
                .thenThrow(new IllegalArgumentException("All numbers must be positive"));

        mockMvc.perform(get("/api/add").param("a", "-10").param("b", "5"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("All numbers must be positive"));
    }
}
