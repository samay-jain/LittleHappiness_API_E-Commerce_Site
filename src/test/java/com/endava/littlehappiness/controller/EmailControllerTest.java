package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.MailSenderServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class EmailControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private MailSenderServiceImpl mailSenderService;

    @InjectMocks
    private EmailController emailController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(emailController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testSentHtmlEmbeddedEmail() throws Exception {
        OrdersDTO order = new OrdersDTO();
        ApiResponse<String> response = ApiResponse.success(ConstantLiterals.EMAIL_SENT_SUCCESS.getValue(), ConstantLiterals.SUCCESS.getValue());
        
        when(mailSenderService.sendEmailWithHtmlBodyForOrderConfirmation(order)).thenReturn(response);

        mockMvc.perform(post(Routes.REQUEST_MAPPING_EMAIL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.EMAIL_SENT_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data").value(ConstantLiterals.SUCCESS.getValue()));
    }

    @Test
    void testSentHtmlEmbeddedEmailFailure() throws Exception {
        OrdersDTO order = new OrdersDTO();
        ApiResponse<String> response = ApiResponse.failure(ConstantLiterals.EMAIL_SENDING_FAIL.getValue());
        
        when(mailSenderService.sendEmailWithHtmlBodyForOrderConfirmation(order)).thenReturn(response);

        mockMvc.perform(post(Routes.REQUEST_MAPPING_EMAIL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.EMAIL_SENDING_FAIL.getValue()))
                .andExpect(jsonPath("$.data").doesNotExist());
    }

    @Test
    void testSentHtmlEmbeddedEmailInvalidRequest() throws Exception {
        mockMvc.perform(post(Routes.REQUEST_MAPPING_EMAIL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("[]"))
                .andExpect(status().is4xxClientError());
    }
}
