package com.endava.littlehappiness.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.endava.littlehappiness.dtos.CategoryDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.CategoryServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * Handles all the API Calls requests related to the Category entity and also
 * provides various methods to interact with the Category Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_CATEGORY)
@RequiredArgsConstructor
public class CategoryController {

	private final CategoryServiceImpl categoryService;

	/**
	 * Handles the request to fetch all the category names
	 * 
	 * @return ResponseEntity<ApiResponse<List<String>>> response containing the
	 *         ApiResponse
	 */
	@GetMapping(path = Routes.GET_ALL_CATEGORY_NAMES)
	public ResponseEntity<ApiResponse<List<String>>> fetchAllCategoryNames() {
		return new ResponseEntity<>(categoryService.getAllCategoryNames(), HttpStatus.OK);
	}

	/**
	 * Handles the request to fetch all the categories
	 * 
	 * @return ResponseEntity<ApiResponse<List<CategoryDTO>>> response containing
	 *         the ApiResponse
	 */
	@GetMapping(path = Routes.ALL)
	public ResponseEntity<ApiResponse<List<CategoryDTO>>> fetchAllCategories() {
		return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatus.OK);
	}
}
