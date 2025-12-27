package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.OrderServiceImpl;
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
import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private OrderServiceImpl orderService;

    @InjectMocks
    private OrderController orderController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testGetOrdersByUserId() throws Exception {
        int userId = 1;
        List<OrdersDTO> orders = Arrays.asList(new OrdersDTO());
        ApiResponse<List<OrdersDTO>> response = ApiResponse.success(ConstantLiterals.ORDERS_FETCHED_SUCCESS.getValue(), orders);
        
        when(orderService.getAllOrdersOfUser()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_ORDER+Routes.GET_ORDERS_BY_USERID)
                .param("userId", String.valueOf(userId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.ORDERS_FETCHED_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    void testGetOrdersByUserIdNotFound() throws Exception {
        int userId = 99;
        ApiResponse<List<OrdersDTO>> response = ApiResponse.failure(ConstantLiterals.ORDERS_NOT_FOUND.getValue());
        
        when(orderService.getAllOrdersOfUser()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_ORDER+Routes.GET_ORDERS_BY_USERID)
                .param("userId", String.valueOf(userId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.ORDERS_NOT_FOUND.getValue()));
    }

    @Test
    void testPlaceOrder() throws Exception {
        OrdersDTO orderDto = new OrdersDTO();
        ApiResponse<OrdersDTO> response = ApiResponse.success(ConstantLiterals.ORDER_PLACED_SUCCESS.getValue(), orderDto);
        
        when(orderService.createOrder(orderDto)).thenReturn(response);

        mockMvc.perform(post(Routes.REQUEST_MAPPING_ORDER+Routes.PLACE_NEW_ORDER)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.ORDER_PLACED_SUCCESS.getValue()));
    }
}
