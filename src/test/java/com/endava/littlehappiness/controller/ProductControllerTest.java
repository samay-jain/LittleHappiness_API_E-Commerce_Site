package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ProductServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private ProductServiceImpl productService;

    @InjectMocks
    private ProductController productController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(productController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testGetProductById() throws Exception {
        int productId = 1;
        ProductDTO product = new ProductDTO();
        ApiResponse<ProductDTO> response = ApiResponse.success(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue(), product);
        
        when(productService.getProduct(productId)).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_PRODUCT+Routes.GET_PRODUCT_BY_ID, productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue()));
    }

    @Test
    void testFetchAllProducts() throws Exception {
        List<ProductDTO> products = Arrays.asList(new ProductDTO(), new ProductDTO());
        ApiResponse<List<ProductDTO>> response = ApiResponse.success(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue(), products);
        
        when(productService.getAllProducts()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_PRODUCT+Routes.ALL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue()))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void testAddProduct() throws Exception {
        ProductDTO product = new ProductDTO();
        MockMultipartFile imageFile = new MockMultipartFile("imageFile", "image.jpg", "image/jpeg", new byte[10]);
        MockMultipartFile productJson = new MockMultipartFile(
            "productDTO", "product.json", "application/json", objectMapper.writeValueAsBytes(product)
        );
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.PRODUCT_SAVED_SUCCESS.getValue(), true);
        
        when(productService.addProduct(any(ProductDTO.class), any(MultipartFile[].class))).thenReturn(response);

        mockMvc.perform(multipart(Routes.REQUEST_MAPPING_PRODUCT+Routes.ADD_NEW_PRODUCT)
                .file(imageFile)
                .file(productJson)
                .contentType(MediaType.MULTIPART_FORM_DATA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.PRODUCT_SAVED_SUCCESS.getValue()));
    }

    @Test
    void testEditProductDetails() throws Exception {
        ProductDTO product = new ProductDTO();
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), true);
        
        when(productService.editProduct(any(ProductDTO.class))).thenReturn(response);

        mockMvc.perform(put(Routes.REQUEST_MAPPING_PRODUCT + Routes.EDIT_PRODUCT)
        		.contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue()));
    }



    @Test
    void testDeleteProduct() throws Exception {
        long productId = 1L;
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.PRODUCT_DELETED_SUCCESS.getValue(), true);
        
        when(productService.deleteProduct(productId)).thenReturn(response);

        mockMvc.perform(delete(Routes.REQUEST_MAPPING_PRODUCT)
                .param("id", String.valueOf(productId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value(ConstantLiterals.PRODUCT_DELETED_SUCCESS.getValue()));
    }
    
    
    @Test
    void testGetAllProductByRetailer() throws Exception{
    	
    	ApiResponse<List<ProductDTO>>response = ApiResponse.success(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue(), Arrays.asList(null, null));
    	
    	when(productService.getAllProductsAddedByRetailer()).thenReturn(response);
    	
    	mockMvc.perform(get(Routes.REQUEST_MAPPING_PRODUCT+Routes.GET_ALL_PRODUCTS_ADDED_BY_RETAILER))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.success").value(true))
        .andExpect(jsonPath("$.message").value(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue()))
        .andExpect(jsonPath("$.data.length()").value(2));
    	
    }
}
