package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.entities.ProductAgeColorImage;

@Component
public class ProductAgeColorImageMapper {
	public ProductAgeColorImage toProductAgeColorImage(ProductAgeColorImageDTO dto) {
		ProductAgeColorImage productAgeColorImage = new ProductAgeColorImage();
		productAgeColorImage.setId(dto.getId());
		productAgeColorImage.setQuantity(dto.getQuantity());
		productAgeColorImage.setIsActiveStatus(dto.getIsActiveStatus());
		productAgeColorImage.setPrice(dto.getPrice());
		return productAgeColorImage;
	}

	public ProductAgeColorImageDTO toProductAgeColorImageDTO(ProductAgeColorImage productAgeColorImage) {
		ProductAgeColorImageDTO dto = new ProductAgeColorImageDTO();
		dto.setId(productAgeColorImage.getId());
		dto.setQuantity(productAgeColorImage.getQuantity());
		dto.setIsActiveStatus(productAgeColorImage.getIsActiveStatus());
		dto.setPrice(productAgeColorImage.getPrice());
		return dto;
	}
}
