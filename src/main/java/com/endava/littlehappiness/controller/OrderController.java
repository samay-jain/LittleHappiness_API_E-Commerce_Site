package com.endava.littlehappiness.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.OrderServiceImpl;

/**
 * handles all the API Call requests related to the Order entity and provides
 * various methods to interact with the Order Service
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_ORDER)
public class OrderController {

	private final OrderServiceImpl orderService;

	/**
	 * Handles the request to get all orders of the user by its userId
	 * 
	 * @return ResponseEntity<ApiResponse<List<OrdersDTO>>> response containing the
	 *         ApiResponse
	 */
	@GetMapping(path = Routes.GET_ORDERS_BY_USERID)
	public ResponseEntity<ApiResponse<List<OrdersDTO>>> getOrdersByUserId() {
		return new ResponseEntity<>(orderService.getAllOrdersOfUser(), HttpStatus.OK);
	}

	/**
	 * Handles the request to save a new order in the system
	 * 
	 * @param orderDto Order data object containing the complete order information
	 * @return ResponseEntity<ApiResponse<OrdersDTO>> response containing the
	 *         ApiResponse
	 */
	@PostMapping(path = Routes.PLACE_NEW_ORDER)
	public ResponseEntity<ApiResponse<OrdersDTO>> placeOrder(@RequestBody OrdersDTO orderDto) {
		return new ResponseEntity<>(orderService.createOrder(orderDto), HttpStatus.OK);
	}
}
