package com.endava.littlehappiness.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.entities.Cart;
import com.endava.littlehappiness.mapper.CartItemsMapper;
import com.endava.littlehappiness.mapper.CartMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.CartRepository;
import com.endava.littlehappiness.service.CartService;

import lombok.RequiredArgsConstructor;

/**
 * handles all the requests related to Cart entity and also provides methods to
 * perform CRUD operation. It implements CartService interface
 */
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

	private final CartRepository cartRepository;
	private final CartMapper cartMapper;
	private final CartItemsMapper cartItemsMapper;

	/**
	 * Fetches the Cart data object using userId
	 * 
	 * @param userId id of the user for which cart is to be fetched
	 * @return ApiResponse<CartDTO> - for success ApiResponse containing the cart
	 *         data object - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<CartDTO> getCartById(long userId) {
		Cart cart = cartRepository.findByUserId(userId);
		if (Optional.ofNullable(cart).isEmpty())
			return ApiResponse.failure(ConstantLiterals.CART_FETCH_FAIL.getValue());

		CartDTO cartDTO = cartMapper.toCartDTO(cart);
		cartDTO.setCartItems(cart.getCartItems().stream().map(cartItemsMapper::toCartItemsDTO).toList());
		return ApiResponse.success(ConstantLiterals.CART_FETCHED_SUCCESS.getValue(), cartDTO);
	}

}
