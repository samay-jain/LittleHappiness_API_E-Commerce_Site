package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.AddressServiceImpl;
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
import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class AddressControllerTest {

    private MockMvc mockMvc;
  
    @Mock
    private AddressServiceImpl addressService;
    @Mock
    private UsersServiceImpl usersService;
    @InjectMocks
    private AddressController addressController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(addressController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testGetAllAddresses() throws Exception {
        String token = "mockToken";
        int userId = 1;
        List<AddressDTO> addressList = Arrays.asList(new AddressDTO());
        ApiResponse<List<AddressDTO>> response = ApiResponse.success(ConstantLiterals.ADDRESS_FETCHED_SUCCESS.getValue(), addressList);

        UsersDTO users = new UsersDTO();
        users.setId(userId);
        
        when(addressService.getAllAddressOfUser()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_ADDRESS+Routes.ALL)
                .header(ConstantLiterals.AUTHORIZATION_HEADER.getValue(), "Bearer " + token))
                .andExpect(status().isOk());
    }


    @Test
    void testAddNewAddressInvalidRequest() throws Exception {
        mockMvc.perform(post(Routes.REQUEST_MAPPING_ADDRESS+Routes.NEWADDRESS)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testEditAddressesInvalidRequest() throws Exception {
        mockMvc.perform(put(Routes.REQUEST_MAPPING_ADDRESS+Routes.EDITADDRESS)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isBadRequest());
    }

   
    @Test
    void testEditIndividualAddress() throws Exception {
        AddressDTO addressDTO = new AddressDTO();
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), true);
        
        when(addressService.editAddressById(any(AddressDTO.class))).thenReturn(response);

        mockMvc.perform(put(Routes.REQUEST_MAPPING_ADDRESS+Routes.EDIT_ADDRESS_BY_ID)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addressDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue()));
    }
    
    
    @Test
    void testDeleteAddressInvalidParams() throws Exception {
        mockMvc.perform(delete(Routes.REQUEST_MAPPING_ADDRESS+Routes.DELETEADDRESS))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testAddNewAddress() throws Exception {
        List<AddressDTO> addressList = Arrays.asList(new AddressDTO());
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), true);

        when(addressService.addNewAddress(addressList)).thenReturn(response);

        mockMvc.perform(post(Routes.REQUEST_MAPPING_ADDRESS+Routes.NEWADDRESS)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addressList)))
                .andExpect(status().isOk());
    }

    @Test
    void testEditAddresses() throws Exception {
        List<AddressDTO> addressList = Arrays.asList(new AddressDTO());
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), true);

        when(addressService.editAddress(addressList)).thenReturn(response);

        mockMvc.perform(put(Routes.REQUEST_MAPPING_ADDRESS+Routes.EDITADDRESS)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addressList)))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteAddress() throws Exception {
        long addressId = 10;
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.ADDRESS_DELETED_SUCCESS.getValue(), true);

        when(addressService.deleteAddress(addressId)).thenReturn(response);

        mockMvc.perform(delete(Routes.REQUEST_MAPPING_ADDRESS+Routes.DELETEADDRESS)
                .param("addressId", String.valueOf(addressId)))
                .andExpect(status().isOk());
    }
}
