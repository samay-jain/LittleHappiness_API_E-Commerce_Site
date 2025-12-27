package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.entities.Cart;

@Component
public class CartMapper {
	public CartDTO toCartDTO(Cart cart) {
		CartDTO dto = new CartDTO();
		dto.setId(cart.getId());
		return dto;
	}

	public Cart toCart(CartDTO dto) {
		Cart cart = new Cart();
		cart.setId(dto.getId());
		return cart;
	}
}
