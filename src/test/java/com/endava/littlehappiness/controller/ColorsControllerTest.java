package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ColorsServiceImpl;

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
class ColorsControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private ColorsServiceImpl colorsService;

    @InjectMocks
    private ColorsController colorsController;


    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(colorsController).build();
    }

    @Test
    void testGetListOfColors() throws Exception {
    	
    	ColorsDTO colorsDTO1 = new ColorsDTO();
    	ColorsDTO colorsDTO2 = new ColorsDTO();
    	
    	colorsDTO1.setId(1);
    	colorsDTO1.setColor("Red");
    	
    	colorsDTO2.setId(2);
    	colorsDTO2.setColor("Blue");
    	
        List<ColorsDTO> colors = Arrays.asList(colorsDTO1, colorsDTO2);
        ApiResponse<List<ColorsDTO>> response = ApiResponse.success(ConstantLiterals.COLORS_FETCHED_SUCCESS.getValue(), colors);
        
        when(colorsService.getListOfColors()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_COLORS)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.COLORS_FETCHED_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void testGetListOfColorsEmpty() throws Exception {
        ApiResponse<List<ColorsDTO>> response = ApiResponse.success(ConstantLiterals.COLORS_FETCH_FAIL.getValue(), Arrays.asList());
        
        when(colorsService.getListOfColors()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_COLORS)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.COLORS_FETCH_FAIL.getValue()))
                .andExpect(jsonPath("$.data.length()").value(0));
    }

    @Test
    void testGetListOfColorsServiceFailure() throws Exception {
        ApiResponse<List<ColorsDTO>> response = ApiResponse.failure(ConstantLiterals.COLORS_FETCH_FAIL.getValue());
        
        when(colorsService.getListOfColors()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_COLORS)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.COLORS_FETCH_FAIL.getValue()))
                .andExpect(jsonPath("$.data").doesNotExist());
    }
}
