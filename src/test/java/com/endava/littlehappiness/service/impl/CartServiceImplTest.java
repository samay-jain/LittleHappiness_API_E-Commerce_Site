package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.entities.Cart;
import com.endava.littlehappiness.entities.CartItems;
import com.endava.littlehappiness.mapper.CartItemsMapper;
import com.endava.littlehappiness.mapper.CartMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.CartRepository;

@ExtendWith(MockitoExtension.class)
class CartServiceImplTest {

	@Mock
	private CartRepository cartRepository;

	@Mock
	private CartMapper cartMapper;

	@Mock
	private CartItemsMapper cartItemsMapper;

	@InjectMocks
	private CartServiceImpl cartService;

	private Cart cart;
	private CartDTO cartDTO;
	private List<CartItems> cartItems;
	private List<CartItemsDTO> cartItemsDTOs;

	@BeforeEach
	public void setUp() {
		cart = new Cart();
		cart.setId(1L);

		CartItems item = new CartItems();
		item.setId(2L);

		cartItems = List.of(item);
		cart.setCartItems(cartItems);

		cartDTO = new CartDTO();
		cartItemsDTOs = cartItems.stream().map(cartItemsMapper::toCartItemsDTO).toList();
	}

	@Test
	void testGetCartByIdSuccess() {
		when(cartRepository.findByUserId(1L)).thenReturn(cart);
		when(cartMapper.toCartDTO(cart)).thenReturn(cartDTO);
		when(cartItemsMapper.toCartItemsDTO(cartItems.get(0))).thenReturn(cartItemsDTOs.get(0));

		ApiResponse<CartDTO> response = cartService.getCartById(1L);

		assertNotNull(response);
		assertEquals(ConstantLiterals.CART_FETCHED_SUCCESS.getValue(), response.message());
		assertEquals(cartDTO, response.data());
	}

	@Test
	void testGetCartByIdFailure() {
		when(cartRepository.findByUserId(1L)).thenReturn(null);

		ApiResponse<CartDTO> response = cartService.getCartById(1L);

		assertNotNull(response);
		assertEquals(ConstantLiterals.CART_FETCH_FAIL.getValue(), response.message());
	}
}
