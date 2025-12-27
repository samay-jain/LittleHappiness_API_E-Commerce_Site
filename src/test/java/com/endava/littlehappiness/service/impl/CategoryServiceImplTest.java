package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.endava.littlehappiness.dtos.CategoryDTO;
import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.entities.Category;
import com.endava.littlehappiness.entities.Product;
import com.endava.littlehappiness.mapper.CategoryMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.CategoryRepository;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

	@Mock
	private CategoryRepository categoryRepository;

	@Mock
	private CategoryMapper categoryMapper;

	@Mock
	private ProductMapper productMapper;

	@InjectMocks
	private CategoryServiceImpl categoryService;

	private Category category;
	private CategoryDTO categoryDTO;
	private Product product;
	private ProductDTO productDTO;

	@BeforeEach
	void setUp() {
		category = new Category();
		category.setId(1L);
		category.setName("Electronics");

		product = new Product();
		product.setId(1L);
		product.setName("Laptop");
		category.setProducts(List.of(product));

		categoryDTO = new CategoryDTO();
		categoryDTO.setId(1L);
		categoryDTO.setName("Electronics");

		productDTO = new ProductDTO();
		productDTO.setId(1L);
		productDTO.setName("Laptop");
	}

	@Test
	void testGetAllCategoryNamesSuccess() {
		when(categoryRepository.findAll()).thenReturn(List.of(category));

		ApiResponse<List<String>> response = categoryService.getAllCategoryNames();

		assertTrue(response.success());
		assertEquals(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue(), response.message());
		assertEquals(1, response.data().size());
		assertEquals("Electronics", response.data().get(0));
	}

	@Test
	void testGetAllCategoryNamesFailure() {
		when(categoryRepository.findAll()).thenReturn(Collections.emptyList());

		ApiResponse<List<String>> response = categoryService.getAllCategoryNames();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.CATEGORY_NOT_FOUND.getValue(), response.message());
		assertNull(response.data());
	}

	@Test
	void testGetAllCategoriesSuccess() {
		when(categoryRepository.findAll()).thenReturn(List.of(category));
		when(categoryMapper.toCategoryDTO(category)).thenReturn(categoryDTO);
		when(productMapper.toProductDTO(product)).thenReturn(productDTO);

		ApiResponse<List<CategoryDTO>> response = categoryService.getAllCategories();

		assertTrue(response.success());
		assertEquals(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue(), response.message());
		assertEquals(1, response.data().size());
		assertEquals("Electronics", response.data().get(0).getName());
		assertEquals(1, response.data().get(0).getProducts().size());
		assertEquals("Laptop", response.data().get(0).getProducts().get(0).getName());
	}

	@Test
	void testGetAllCategoriesFailure() {
		when(categoryRepository.findAll()).thenReturn(Collections.emptyList());

		ApiResponse<List<CategoryDTO>> response = categoryService.getAllCategories();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.CATEGORY_NOT_FOUND.getValue(), response.message());
		assertNull(response.data());
	}
}
