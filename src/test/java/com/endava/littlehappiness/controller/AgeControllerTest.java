package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.AgeServiceImpl;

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
class AgeControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private AgeServiceImpl ageService;

    @InjectMocks
    private AgeController ageController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(ageController).build();
    }

    @Test
    void testGetListOfAgeGroups() throws Exception {
    	
    	AgeDTO ageDTO1 = new AgeDTO();
    	AgeDTO ageDTO2 = new AgeDTO();
    	
    	ageDTO1.setId(1);
    	ageDTO1.setAgeGroup("1-2");
    	
    	ageDTO2.setId(2);
    	ageDTO2.setAgeGroup("3-5");
    	
        List<AgeDTO> ageList = Arrays.asList(ageDTO1, ageDTO2);
        ApiResponse<List<AgeDTO>> response = ApiResponse.success(ConstantLiterals.AGELIST_FETCHED_SUCCESS.getValue(), ageList);
        
        when(ageService.getListOfAllAge()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_AGE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.AGELIST_FETCHED_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void testGetListOfAgeGroupsEmpty() throws Exception {
        ApiResponse<List<AgeDTO>> response = ApiResponse.success(ConstantLiterals.AGELIST_FETCH_FAIL.getValue(), Arrays.asList());
        
        when(ageService.getListOfAllAge()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_AGE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.AGELIST_FETCH_FAIL.getValue()))
                .andExpect(jsonPath("$.data.length()").value(0));
    }

    @Test
    void testGetListOfAgeGroupsServiceFailure() throws Exception {
        ApiResponse<List<AgeDTO>> response = ApiResponse.failure(ConstantLiterals.AGELIST_FETCH_FAIL.getValue());
        
        when(ageService.getListOfAllAge()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_AGE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.AGELIST_FETCH_FAIL.getValue()))
                .andExpect(jsonPath("$.data").doesNotExist());
    }
}
