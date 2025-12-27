package com.endava.littlehappiness.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.CategoryDTO;
import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.entities.Category;
import com.endava.littlehappiness.mapper.CategoryMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.CategoryRepository;
import com.endava.littlehappiness.service.CategoryService;

import lombok.RequiredArgsConstructor;

/**
 * handles all the requests related to Category entity. Also provides the
 * functionality for CRUD operation on Category It implements CategoryService
 * interface
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;
	private final CategoryMapper categoryMapper;
	private final ProductMapper productMapper;

	/**
	 * Fetches and returns the list of category names from the repository
	 * 
	 * @returns ApiRespose<List<String>> - for success ApiResponse of list of
	 *          category names - for failure ApiResponse of String containing error
	 *          message
	 */
	public ApiResponse<List<String>> getAllCategoryNames() {
		List<Category> categoryList = categoryRepository.findAll();
		List<String> categoryNames = categoryList.stream().map(Category::getName).toList();
		if (!categoryNames.isEmpty())
			return ApiResponse.success(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue(), categoryNames);
		else
			return ApiResponse.failure(ConstantLiterals.CATEGORY_NOT_FOUND.getValue());
	}

	/**
	 * Fetches all the categories in from the repository and returns it as a list
	 * 
	 * @returns ApiResponse<List<CategoryDTO>> - for success ApiResponse containing
	 *          list of all category data objects - for failure ApiResponse
	 *          containing an error message
	 */
	@Override
	public ApiResponse<List<CategoryDTO>> getAllCategories() {
		List<Category> categoryList = categoryRepository.findAll();
		if (categoryList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.CATEGORY_NOT_FOUND.getValue());

		List<CategoryDTO> categoryDTOs = categoryList.stream().map(category -> {
			CategoryDTO dto = categoryMapper.toCategoryDTO(category);
			List<ProductDTO> productsDtos = category.getProducts().stream().map(productMapper::toProductDTO).toList();
			dto.setProducts(productsDtos);
			return dto;
		}).toList();
		return ApiResponse.success(ConstantLiterals.CATEGORY_FETCHED_SUCCESS.getValue(), categoryDTOs);
	}
}
