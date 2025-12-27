package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.entities.Cart;

class CartMapperTest {

	private CartMapper cartMapper;

	@BeforeEach
	void setUp() {
		cartMapper = new CartMapper();
	}

	@Test
	void testToCartDTO() {
		Cart cart = new Cart();
		cart.setId(1L);

		CartDTO dto = cartMapper.toCartDTO(cart);
		assertNotNull(dto);
		assertEquals(1L, dto.getId());
	}

	@Test
	void testToCart() {
		CartDTO dto = new CartDTO();
		dto.setId(2L);

		Cart cart = cartMapper.toCart(dto);
		assertNotNull(cart);
		assertEquals(2L, cart.getId());
	}
}
