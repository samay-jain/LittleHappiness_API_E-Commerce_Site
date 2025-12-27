package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.CartServiceImpl;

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
class CartControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private CartServiceImpl cartService;

    @InjectMocks
    private CartController cartController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(cartController).build();
    }

    @Test
    void testGetCartByUserId() throws Exception {
        int userId = 1;
        UsersDTO usersDTO = new UsersDTO();
        usersDTO.setId(userId);
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(1);
        cartDTO.setUser(usersDTO);
    
        ApiResponse<CartDTO> response = ApiResponse.success(ConstantLiterals.CART_FETCHED_SUCCESS.getValue(), cartDTO);
        
        when(cartService.getCartById(userId)).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CART+Routes.USERID)
                .param("userId", String.valueOf(userId))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CART_FETCHED_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data.user.id").value(userId));
    }

    @Test
    void testGetCartByUserIdNotFound() throws Exception {
        int userId = 99;
        ApiResponse<CartDTO> response = ApiResponse.failure(ConstantLiterals.CART_FETCH_FAIL.getValue());
        
        when(cartService.getCartById(userId)).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CART+Routes.USERID)
                .param("userId", String.valueOf(userId))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CART_FETCH_FAIL.getValue()))
                .andExpect(jsonPath("$.data").doesNotExist());
    }

    @Test
    void testGetCartByUserIdMissingParameter() throws Exception {
        mockMvc.perform(get(Routes.REQUEST_MAPPING_CART+Routes.USERID)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}
