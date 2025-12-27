package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.entities.CartItems;

@Component
public class CartItemsMapper {
	public CartItemsDTO toCartItemsDTO(CartItems cartItems) {
		CartItemsDTO dto = new CartItemsDTO();
		dto.setId(cartItems.getId());
		dto.setOrderQuantity(cartItems.getOrderQuantity());
		return dto;
	}

	public CartItems toCartItems(CartItemsDTO dto) {
		CartItems cartItems = new CartItems();
		cartItems.setId(dto.getId());
		cartItems.setOrderQuantity(dto.getOrderQuantity());
		return cartItems;
	}
}
