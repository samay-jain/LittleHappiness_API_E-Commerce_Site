package com.endava.littlehappiness.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface ProductService {
	public ApiResponse<List<ProductDTO>> getAllProducts();
	public ApiResponse<ProductDTO> getProduct(long id);
	public ApiResponse<Boolean> addProduct(ProductDTO productDTO, MultipartFile[] imageFiles);
	public ApiResponse<Boolean> editProduct(ProductDTO productDTO);
	public ApiResponse<Boolean> deleteProduct(long productId);
	public ApiResponse<List<ProductDTO>> getAllProductsAddedByRetailer();
}
