package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.entities.CartItems;

class CartItemsMapperTest {

	private CartItemsMapper cartItemsMapper;

	@BeforeEach
	void setUp() {
		cartItemsMapper = new CartItemsMapper();
	}

	@Test
	void testToCartItemsDTO() {
		CartItems cartItems = new CartItems();
		cartItems.setId(1L);
		cartItems.setOrderQuantity(5);
		CartItemsDTO dto = cartItemsMapper.toCartItemsDTO(cartItems);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals(5, dto.getOrderQuantity());
	}

	@Test
	void testToCartItems() {
		CartItemsDTO dto = new CartItemsDTO();
		dto.setId(2L);
		dto.setOrderQuantity(10);

		CartItems cartItems = cartItemsMapper.toCartItems(dto);
		assertNotNull(cartItems);
		assertEquals(2L, cartItems.getId());
		assertEquals(10, cartItems.getOrderQuantity());
	}
}
