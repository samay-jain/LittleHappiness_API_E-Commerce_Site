package com.endava.littlehappiness.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.CartItemsServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * Handles all the API Call requests related to the CartItems entity and also
 * provides various methods to interact with the CartItems Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_CARTITEMS)
@RequiredArgsConstructor
public class CartItemsController {

	private final CartItemsServiceImpl cartItemsService;

	/**
	 * Handles the request to fetch all the cartItems of user
	 * 
	 * @return ResponseEntity<ApiResponse<List<CartItemsDTO>>> response containing
	 *         the ApiResponse
	 */
	@GetMapping(path = Routes.CART_ITEMS_OF_USER)
	public ResponseEntity<ApiResponse<List<CartItemsDTO>>> getCartItemsOfUser() {
		return new ResponseEntity<>(cartItemsService.getCartItemsOfUser(), HttpStatus.OK);
	}

	/**
	 * Handles the request to add Cart Items in the system using CartId
	 * 
	 * @param dto Cart item data object containing the complete Cart item data to be
	 *            added
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PostMapping(path = Routes.ADD_CART_ITEM)
	public ResponseEntity<ApiResponse<Boolean>> addCartItemsWithCartId(@RequestBody CartItemsDTO dto) {
		return new ResponseEntity<>(cartItemsService.addCartItem(dto), HttpStatus.OK);
	}

	/**
	 * Handles the request to update cart item
	 * 
	 * @param dto cart item with the updated data
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PutMapping(path = Routes.UPDATE_CART_ITEM)
	public ResponseEntity<ApiResponse<Boolean>> updateCartItemsWithCartId(@RequestBody CartItemsDTO dto) {
		return new ResponseEntity<>(cartItemsService.updateCartItemById(dto), HttpStatus.OK);
	}

	/**
	 * handles request to delete all cartItems
	 * 
	 * @param cartId cartId of the cart
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@DeleteMapping(path = Routes.DELETE_ALL_BY_CART_ID)
	public ResponseEntity<ApiResponse<Boolean>> deleteCartItemsByCartId() {
		return new ResponseEntity<>(cartItemsService.deleteCartItemsByCartId(), HttpStatus.OK);
	}

	/**
	 * handles request to delete the individual cartItem using cartItemId
	 * 
	 * @param cartItemId id of the CartItem
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@DeleteMapping(path = Routes.DELETE_BY_CARTITEM_ID)
	public ResponseEntity<ApiResponse<Boolean>> deleteByCartItemId(@RequestParam int cartItemId) {
		return new ResponseEntity<>(cartItemsService.deleteCartItemById(cartItemId), HttpStatus.OK);
	}

	/**
	 * handles the request to check if cartItem is already present or not
	 * 
	 * @param productAgeColorImageId Id of the ProductAgeColorImage
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@GetMapping(path = Routes.ISCARTITEM_ALREADY_PRESENT)
	public ResponseEntity<ApiResponse<Boolean>> isItemAlreadyPresentInCart(@RequestParam int productAgeColorImageId) {
		return new ResponseEntity<>(cartItemsService.isItemAlreadyInCart(productAgeColorImageId), HttpStatus.OK);
	}

	/**
	 * handles the request to get the total count of quantity of cartItems
	 * 
	 * @return ResponseEntity<ApiResponse<Long>> response containing the ApiResponse
	 */
	@GetMapping(path = Routes.CART_ITEMS_QUANTITY_COUNT)
	public ResponseEntity<ApiResponse<Long>> getCartItemsQuantitySum() {
		return new ResponseEntity<>(cartItemsService.getCartItemsCount(), HttpStatus.OK);
	}
}
