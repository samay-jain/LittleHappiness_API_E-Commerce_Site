package com.endava.littlehappiness.service;

import java.util.List;

import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface CartItemsService {
	ApiResponse<List<CartItemsDTO>> getCartItemsOfUser();

	ApiResponse<Boolean> addCartItem(CartItemsDTO cartItemsDTO);

	ApiResponse<Boolean> updateCartItemById(CartItemsDTO cartItemsDTO);

	ApiResponse<Boolean> deleteCartItemsByCartId();

	ApiResponse<Boolean> deleteCartItemById(long cartItemId);

	ApiResponse<Boolean> isItemAlreadyInCart(long productAgeColorImageId);

	ApiResponse<Long> getCartItemsCount();
}
