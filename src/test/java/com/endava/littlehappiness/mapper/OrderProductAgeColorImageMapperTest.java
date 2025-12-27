package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.OrderProductAgeColorImageDTO;
import com.endava.littlehappiness.entities.OrderProductAgeColorImage;

class OrderProductAgeColorImageMapperTest {

	private OrderProductAgeColorImageMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new OrderProductAgeColorImageMapper();
	}

	@Test
	void testToOrderProductDTO() {
		OrderProductAgeColorImage orderProduct = new OrderProductAgeColorImage();
		orderProduct.setId(1L);
		orderProduct.setOrderQuantity(5);
		OrderProductAgeColorImageDTO dto = mapper.toOrderProductDTO(orderProduct);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals(5, dto.getOrderQuantity());
	}

	@Test
	void testToOrderProduct() {
		OrderProductAgeColorImageDTO dto = new OrderProductAgeColorImageDTO();
		dto.setId(2L);
		dto.setOrderQuantity(10);
		OrderProductAgeColorImage orderProduct = mapper.toOrderProduct(dto);
		assertNotNull(orderProduct);
		assertEquals(2L, orderProduct.getId());
		assertEquals(10, orderProduct.getOrderQuantity());
	}
}
