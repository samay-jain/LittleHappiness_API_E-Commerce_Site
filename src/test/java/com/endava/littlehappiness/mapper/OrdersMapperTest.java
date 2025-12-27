package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.entities.Orders;

class OrdersMapperTest {

	private OrdersMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new OrdersMapper();
	}

	@Test
	void testToOrdersDTO() {
		Orders orders = new Orders();
		orders.setId(1L);
		orders.setTotalAmount(100.50);
		orders.setDateAndTime(LocalDateTime.of(2025, 02, 28, 11, 22));

		OrdersDTO dto = mapper.toOrdersDTO(orders);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals(100.50, dto.getTotalAmount());
		assertEquals(LocalDateTime.of(2025, 02, 28, 11, 22), dto.getDateAndTime());
	}

	@Test
	void testToOrders() {
		OrdersDTO dto = new OrdersDTO();
		dto.setId(2L);
		dto.setTotalAmount(200.75);
		dto.setDateAndTime(LocalDateTime.of(2025, 02, 28, 11, 22));

		Orders orders = mapper.toOrders(dto);
		assertNotNull(orders);
		assertEquals(2L, orders.getId());
		assertEquals(200.75, orders.getTotalAmount());
		assertEquals(LocalDateTime.of(2025, 02, 28, 11, 22), orders.getDateAndTime());
	}
}
