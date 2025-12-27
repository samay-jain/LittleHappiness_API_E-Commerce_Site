package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.CategoryDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.CategoryServiceImpl;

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
class CategoryControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private CategoryServiceImpl categoryService;

    @InjectMocks
    private CategoryController categoryController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(categoryController).build();
    }

    @Test
    void testFetchAllCategoryNames() throws Exception {
        List<String> categoryNames = Arrays.asList("Toys", "Clothes", "Books");
        ApiResponse<List<String>> response = ApiResponse.success(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue(), categoryNames);
        
        when(categoryService.getAllCategoryNames()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CATEGORY+Routes.GET_ALL_CATEGORY_NAMES)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data.length()").value(3));
    }

    @Test
    void testFetchAllCategoryNamesEmpty() throws Exception {
        ApiResponse<List<String>> response = ApiResponse.success(ConstantLiterals.CATEGORY_NOT_FOUND.getValue(), Arrays.asList());
        
        when(categoryService.getAllCategoryNames()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CATEGORY+Routes.GET_ALL_CATEGORY_NAMES)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CATEGORY_NOT_FOUND.getValue()))
                .andExpect(jsonPath("$.data.length()").value(0));
    }

    @Test
    void testFetchAllCategories() throws Exception {
    	
    	CategoryDTO categoryDTO1 = new CategoryDTO();
    	categoryDTO1.setId(1);
    	categoryDTO1.setName("Toys");
    	
    	CategoryDTO categoryDTO2 = new CategoryDTO();
    	categoryDTO2.setId(2);
    	categoryDTO2.setName("Clothes");
    	
        List<CategoryDTO> categories = Arrays.asList(categoryDTO1 , categoryDTO2);
        ApiResponse<List<CategoryDTO>> response = ApiResponse.success(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue(), categories);
        
        when(categoryService.getAllCategories()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CATEGORY+Routes.ALL)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void testFetchAllCategoriesEmpty() throws Exception {
        ApiResponse<List<CategoryDTO>> response = ApiResponse.success(ConstantLiterals.CATEGORY_NOT_FOUND.getValue(), Arrays.asList());
        
        when(categoryService.getAllCategories()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CATEGORY+Routes.ALL)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CATEGORY_NOT_FOUND.getValue()))
                .andExpect(jsonPath("$.data.length()").value(0));
    }

    @Test
    void testFetchAllCategoriesServiceFailure() throws Exception {
        ApiResponse<List<CategoryDTO>> response = ApiResponse.failure(ConstantLiterals.CATEGORY_FETCH_FAIL.getValue());
        
        when(categoryService.getAllCategories()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CATEGORY+Routes.ALL)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CATEGORY_FETCH_FAIL.getValue()))
                .andExpect(jsonPath("$.data").doesNotExist());
    }
}
