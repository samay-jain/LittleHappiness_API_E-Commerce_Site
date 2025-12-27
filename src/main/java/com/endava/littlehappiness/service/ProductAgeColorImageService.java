package com.endava.littlehappiness.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductIDAndQuantityDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface ProductAgeColorImageService {
	public ApiResponse<Boolean>reduceQuantityOfProduct(List<ProductIDAndQuantityDTO>productIDAndQuantityDTOs);
	public ApiResponse<Boolean>updateProductAgeColorImage(ProductAgeColorImageDTO dto, MultipartFile image);
	public ApiResponse<Boolean>deleteProductAgeColorImage(long productAgeColorImageId);
}
