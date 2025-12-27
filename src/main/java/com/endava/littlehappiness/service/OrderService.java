package com.endava.littlehappiness.service;

import java.util.List;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface OrderService {
	public ApiResponse<List<OrdersDTO>> getAllOrdersOfUser();
	public ApiResponse<OrdersDTO> createOrder(OrdersDTO ordersDTO);
}
