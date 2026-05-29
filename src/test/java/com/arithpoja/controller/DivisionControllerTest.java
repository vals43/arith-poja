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

@WebMvcTest(DivisionController.class)
class DivisionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private com.arithpoja.service.DivisionService service;

    @Test
    void shouldDivAndReturnResult() throws Exception {
        when(service.divide(anyDouble(), anyDouble())).thenReturn(2.0);

        mockMvc.perform(get("/api/div").param("a", "10").param("b", "5"))
                .andExpect(status().isOk())
                .andExpect(content().string("2.0"));
    }
}
