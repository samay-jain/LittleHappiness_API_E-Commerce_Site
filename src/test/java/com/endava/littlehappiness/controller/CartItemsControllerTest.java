package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.CartItemsServiceImpl;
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
class CartItemsControllerTest {

    private MockMvc mockMvc;
    
    @Mock
    private CartItemsServiceImpl cartItemsService;

    @InjectMocks
    private CartItemsController cartItemsController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(cartItemsController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testGetCartItemsOfUser() throws Exception {
        int cartId = 1;
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(cartId);
        CartItemsDTO cartItemsDTO = new CartItemsDTO();
        cartItemsDTO.setCart(cartDTO);
        cartItemsDTO.setId(1);
        
        List<CartItemsDTO> cartItems = Arrays.asList(cartItemsDTO);
        ApiResponse<List<CartItemsDTO>> response = ApiResponse.success(ConstantLiterals.CART_FETCHED_SUCCESS.getValue(), cartItems);
        
        when(cartItemsService.getCartItemsOfUser()).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CARTITEMS+Routes.CART_ITEMS_OF_USER)
                .param("cartId", String.valueOf(cartId)))
                .andExpect(status().isOk());
    }

    @Test
    void testAddCartItemsWithCartId() throws Exception {
    	int cartId = 1;
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(cartId);
        CartItemsDTO cartItemsDTO = new CartItemsDTO();
        cartItemsDTO.setCart(cartDTO);
        cartItemsDTO.setId(1);
        
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.CARTITEM_ADDED_SUCCESS.getValue(), true);
        
        when(cartItemsService.addCartItem(cartItemsDTO)).thenReturn(response);

        mockMvc.perform(post(Routes.REQUEST_MAPPING_CARTITEMS+Routes.ADD_CART_ITEM)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cartItemsDTO)))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateCartItemsWithCartId() throws Exception {
    	int cartId = 1;
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(cartId);
        CartItemsDTO cartItemsDTO = new CartItemsDTO();
        cartItemsDTO.setCart(cartDTO);
        cartItemsDTO.setId(1);
        
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.CARTITEM_UPDATED_SUCCESS.getValue(), true);
        
        when(cartItemsService.updateCartItemById(cartItemsDTO)).thenReturn(response);

        mockMvc.perform(put(Routes.REQUEST_MAPPING_CARTITEMS+Routes.UPDATE_CART_ITEM)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cartItemsDTO)))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteCartItemsByCartId() throws Exception {
        int cartId = 1;
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.CARTITEMS_DELETED_SUCCESS.getValue(), true);
        
        when(cartItemsService.deleteCartItemsByCartId()).thenReturn(response);

        mockMvc.perform(delete(Routes.REQUEST_MAPPING_CARTITEMS+Routes.DELETE_ALL_BY_CART_ID)
                .param("cartId", String.valueOf(cartId)))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteByCartItemId() throws Exception {
        int cartItemId = 10;
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.CARTITEM_DELETED_SUCCESS.getValue(), true);
        
        when(cartItemsService.deleteCartItemById(cartItemId)).thenReturn(response);

        mockMvc.perform(delete(Routes.REQUEST_MAPPING_CARTITEMS+Routes.DELETE_BY_CARTITEM_ID)
                .param("cartItemId", String.valueOf(cartItemId)))
                .andExpect(status().isOk());
    }

    @Test
    void testIsItemAlreadyPresentInCart() throws Exception {
        int cartId = 1;
        int productAgeColorImageId = 5;
        ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.CARTITEM_FIND_OPERATION_SUCCESS.getValue(), true);
        
        when(cartItemsService.isItemAlreadyInCart(productAgeColorImageId)).thenReturn(response);

        mockMvc.perform(get(Routes.REQUEST_MAPPING_CARTITEMS+Routes.ISCARTITEM_ALREADY_PRESENT)
                .param("cartId", String.valueOf(cartId))
                .param("productAgeColorImageId", String.valueOf(productAgeColorImageId)))
                .andExpect(status().isOk());
    }
    
    @Test
    void testGetCartItemsQuantitySum() throws Exception {
        ApiResponse<Long> response = ApiResponse.success(ConstantLiterals.CARTITEM_COUNT_FETCH_SUCCESS.getValue(), 1L);
        
        when(cartItemsService.getCartItemsCount()).thenReturn(response);
        
        mockMvc.perform(get(Routes.REQUEST_MAPPING_CARTITEMS + Routes.CART_ITEMS_QUANTITY_COUNT)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) 
                .andExpect(jsonPath("$.success").value(true)) 
                .andExpect(jsonPath("$.message").value(ConstantLiterals.CARTITEM_COUNT_FETCH_SUCCESS.getValue())) 
                .andExpect(jsonPath("$.data").value(1L)); 
    }
}