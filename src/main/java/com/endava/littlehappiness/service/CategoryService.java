package com.endava.littlehappiness.service;

import java.util.List;

import com.endava.littlehappiness.dtos.CategoryDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface CategoryService {
	public ApiResponse<List<String>>getAllCategoryNames();
	public ApiResponse<List<CategoryDTO>> getAllCategories();
}
