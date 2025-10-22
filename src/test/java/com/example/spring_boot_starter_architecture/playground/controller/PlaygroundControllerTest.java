package com.example.spring_boot_starter_architecture.playground.controller;

import com.example.spring_boot_starter_architecture.util.ErrorCode;
import com.example.spring_boot_starter_architecture.util.ErrorMessage;
import com.example.spring_boot_starter_architecture.util.SuccessMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PlaygroundController.class)
class PlaygroundControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnSuccessMessage() throws Exception {
        mockMvc.perform(get("/v1/playground/success-message"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value(SuccessMessage.PLAYGROUND_SUCCESS_MESSAGE));
    }

    @Test
    void shouldReturnSuccessData() throws Exception {
        mockMvc.perform(get("/v1/playground/success-data"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0]").value("Success response with data"));
    }

    @Test
    void shouldReturnError() throws Exception {
        mockMvc.perform(get("/v1/playground/error"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(ErrorMessage.PLAYGROUND_ERROR_MESSAGE));
    }

    @Test
    void shouldReturnErrorWithCode() throws Exception {
        mockMvc.perform(get("/v1/playground/error-with-code"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value(ErrorCode.PLAYGROUND_ERROR_CODE));
    }

}