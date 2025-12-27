package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.entities.Orders;

@Component
public class OrdersMapper {
	public OrdersDTO toOrdersDTO(Orders orders) {
		OrdersDTO dto = new OrdersDTO();
		dto.setDateAndTime(orders.getDateAndTime());
		dto.setId(orders.getId());
		dto.setTotalAmount(orders.getTotalAmount());
		return dto;
	}

	public Orders toOrders(OrdersDTO dto) {
		Orders orders = new Orders();
		orders.setDateAndTime(dto.getDateAndTime());
		orders.setId(dto.getId());
		orders.setTotalAmount(dto.getTotalAmount());
		return orders;
	}
}
