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

@WebMvcTest(SubtractionController.class)
class SubtractionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private com.arithpoja.service.SubtractionService service;

    @Test
    void shouldSubAndReturnResult() throws Exception {
        when(service.subtract(anyDouble(), anyDouble())).thenReturn(5.0);

        mockMvc.perform(get("/api/sub").param("a", "10").param("b", "5"))
                .andExpect(status().isOk())
                .andExpect(content().string("5.0"));
    }
}
