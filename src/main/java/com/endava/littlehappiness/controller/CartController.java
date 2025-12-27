package com.endava.littlehappiness.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.CartServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * handles all the API Call request related to the Cart entity and also provides
 * methods to interact with the Cart Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_CART)
@RequiredArgsConstructor
public class CartController {

	private final CartServiceImpl cartService;

	/**
	 * Handles the request to fetch cartId using the UserId
	 * 
	 * @param userId id of the User
	 * @return ResponseEntity<ApiResponse<CartDTO>> response containing the
	 *         ApiResponse
	 */
	@GetMapping(path = Routes.USERID)
	public ResponseEntity<ApiResponse<CartDTO>> getCartByUserId(@RequestParam int userId) {
		return new ResponseEntity<>(cartService.getCartById(userId), HttpStatus.OK);
	}
}
