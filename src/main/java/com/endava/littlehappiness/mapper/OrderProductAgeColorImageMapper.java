package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.OrderProductAgeColorImageDTO;
import com.endava.littlehappiness.entities.OrderProductAgeColorImage;

@Component
public class OrderProductAgeColorImageMapper {
	public OrderProductAgeColorImageDTO toOrderProductDTO(OrderProductAgeColorImage orderProduct) {
		OrderProductAgeColorImageDTO dto = new OrderProductAgeColorImageDTO();
		dto.setId(orderProduct.getId());
		dto.setOrderQuantity(orderProduct.getOrderQuantity());
		return dto;
	}

	public OrderProductAgeColorImage toOrderProduct(OrderProductAgeColorImageDTO dto) {
		OrderProductAgeColorImage orderProduct = new OrderProductAgeColorImage();
		orderProduct.setId(dto.getId());
		orderProduct.setOrderQuantity(dto.getOrderQuantity());
		return orderProduct;
	}
}
