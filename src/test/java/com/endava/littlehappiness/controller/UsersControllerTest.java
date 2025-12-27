package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.BearerToken;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.UsersServiceImpl;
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
class UsersControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private UsersServiceImpl usersService;

    @InjectMocks
    private UsersController usersController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(usersController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testAddNewUser() throws Exception {
        UsersDTO userDTO = new UsersDTO();
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.USER_CREATED.getValue(), true);
        
        when(usersService.addNewUser(any(UsersDTO.class))).thenReturn(response);

        mockMvc.perform(post(Routes.REQUEST_MAPPING_USERS+Routes.USER_REGISTRATION)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.USER_CREATED.getValue()));
    }

    @Test
    void testLogin() throws Exception {
        UsersDTO userDTO = new UsersDTO();
        BearerToken bearerToken = new BearerToken("mockToken", ConstantLiterals.TOKEN_GENERATED_SUCCESS.getValue(), "Customer");
  
        ApiResponse<BearerToken> response = ApiResponse.success(ConstantLiterals.TOKEN_GENERATED_SUCCESS.getValue(), bearerToken);
        
        when(usersService.validateUser(any(UsersDTO.class))).thenReturn(response);

        mockMvc.perform(post(Routes.REQUEST_MAPPING_USERS+Routes.USER_LOGIN)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.TOKEN_GENERATED_SUCCESS.getValue()));
    }

    @Test
    void testGetUser() throws Exception {
        UsersDTO userDTO = new UsersDTO();
        ApiResponse<UsersDTO> response = ApiResponse.success(ConstantLiterals.USER_FETCHED_SUCCESS.getValue(), userDTO);
        
        when(usersService.getUserByEmail()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_USERS)
                .header("Authorization", "Bearer mockToken"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.USER_FETCHED_SUCCESS.getValue()));
    }

    @Test
    void testEditUserProfile() throws Exception {
        UsersDTO userDTO = new UsersDTO();
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.USER_DETAILS_UPDATED.getValue(), true);
        
        when(usersService.editUser(any(UsersDTO.class))).thenReturn(response);

        mockMvc.perform(put(Routes.REQUEST_MAPPING_USERS+Routes.UPDATE_USER_PROFILE)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.USER_DETAILS_UPDATED.getValue()));
    }

    @Test
    void testDeleteUser() throws Exception {
        long userId = 1;
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.USER_DELETED.getValue(), true);
        
        when(usersService.deleteUser(userId)).thenReturn(response);

        mockMvc.perform(delete(Routes.REQUEST_MAPPING_USERS)
                .param("id", String.valueOf(userId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.USER_DELETED.getValue()));
    }
}
