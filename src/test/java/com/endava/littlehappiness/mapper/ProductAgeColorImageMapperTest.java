package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.entities.ProductAgeColorImage;
import com.endava.littlehappiness.enums.IsActiveStatus;

class ProductAgeColorImageMapperTest {

	private ProductAgeColorImageMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new ProductAgeColorImageMapper();
	}

	@Test
	void testToProductAgeColorImageDTO() {
		ProductAgeColorImage productAgeColorImage = new ProductAgeColorImage();
		productAgeColorImage.setId(1L);
		productAgeColorImage.setQuantity(10);
		productAgeColorImage.setIsActiveStatus(IsActiveStatus.ACTIVE);
		productAgeColorImage.setPrice(500.00);

		ProductAgeColorImageDTO dto = mapper.toProductAgeColorImageDTO(productAgeColorImage);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals(10, dto.getQuantity());
		assertEquals(IsActiveStatus.ACTIVE, dto.getIsActiveStatus());
		assertEquals(500.00, dto.getPrice());
	}

	@Test
	void testToProductAgeColorImage() {
		ProductAgeColorImageDTO dto = new ProductAgeColorImageDTO();
		dto.setId(2L);
		dto.setQuantity(15);
		dto.setIsActiveStatus(IsActiveStatus.INACTIVE);
		dto.setPrice(750.00);

		ProductAgeColorImage productAgeColorImage = mapper.toProductAgeColorImage(dto);

		assertNotNull(productAgeColorImage);
		assertEquals(2L, productAgeColorImage.getId());
		assertEquals(15, productAgeColorImage.getQuantity());
		assertEquals(IsActiveStatus.INACTIVE, productAgeColorImage.getIsActiveStatus());
		assertEquals(750.00, productAgeColorImage.getPrice());
	}
}
