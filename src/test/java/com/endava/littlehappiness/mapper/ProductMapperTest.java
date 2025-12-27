package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.entities.Product;
import com.endava.littlehappiness.enums.Gender;
import com.endava.littlehappiness.enums.IsActiveStatus;

import java.time.LocalDateTime;

class ProductMapperTest {

	private ProductMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new ProductMapper();
	}

	@Test
	void testToProductDTO() {
		Product product = new Product();
		product.setId(1L);
		product.setName("Toy Car");
		product.setDescription("A red toy car");
		product.setBrand("ToyBrand");
		product.setMaxBuyQuantity(5);
		product.setMinBuyQuantity(1);
		product.setGender(Gender.UNISEX);
		product.setStatus(IsActiveStatus.ACTIVE);
		product.setCreatedOn(LocalDateTime.now());

		ProductDTO dto = mapper.toProductDTO(product);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("Toy Car", dto.getName());
		assertEquals("A red toy car", dto.getDescription());
		assertEquals("ToyBrand", dto.getBrand());
		assertEquals(5, dto.getMaxBuyQuantity());
		assertEquals(1, dto.getMinBuyQuantity());
		assertEquals(Gender.UNISEX, dto.getGender());
		assertEquals(IsActiveStatus.ACTIVE, dto.getStatus());
		assertNotNull(dto.getCreatedOn());
	}

	@Test
	void testToProduct() {
		ProductDTO dto = new ProductDTO();
		dto.setId(2L);
		dto.setName("Doll");
		dto.setDescription("A beautiful doll");
		dto.setBrand("DollBrand");
		dto.setMaxBuyQuantity(3);
		dto.setMinBuyQuantity(1);
		dto.setGender(Gender.FEMALE);
		dto.setStatus(IsActiveStatus.ACTIVE);
		dto.setCreatedOn(LocalDateTime.now());

		Product product = mapper.toProduct(dto);

		assertNotNull(product);
		assertEquals(2L, product.getId());
		assertEquals("Doll", product.getName());
		assertEquals("A beautiful doll", product.getDescription());
		assertEquals("DollBrand", product.getBrand());
		assertEquals(3, product.getMaxBuyQuantity());
		assertEquals(1, product.getMinBuyQuantity());
		assertEquals(Gender.FEMALE, product.getGender());
		assertEquals(IsActiveStatus.ACTIVE, product.getStatus());
		assertNotNull(product.getCreatedOn());
	}
}
