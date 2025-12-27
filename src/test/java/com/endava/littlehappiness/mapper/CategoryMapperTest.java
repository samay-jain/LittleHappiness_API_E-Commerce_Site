package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.CategoryDTO;
import com.endava.littlehappiness.entities.Category;

class CategoryMapperTest {

	private CategoryMapper categoryMapper;

	@BeforeEach
	void setUp() {
		categoryMapper = new CategoryMapper();
	}

	@Test
	void testToCategoryDTO() {
		Category category = new Category();
		category.setId(1L);
		category.setName("T-Shirts");

		CategoryDTO dto = categoryMapper.toCategoryDTO(category);
		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("T-Shirts", dto.getName());
	}

	@Test
	void testToCategory() {
		CategoryDTO dto = new CategoryDTO();
		dto.setId(2L);
		dto.setName("Hoodies");

		Category category = categoryMapper.toCategory(dto);
		assertNotNull(category);
		assertEquals(2L, category.getId());
		assertEquals("Hoodies", category.getName());
	}
}
