package com.endava.littlehappiness.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductIDAndQuantityDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ProductAgeColorImageServiceImpl;

import lombok.AllArgsConstructor;

/**
 * Handles all the API Call requests related to the ProductAgeColorImage entity
 * and also provides various methods to interact with ProductAgeColorImage
 * (Product variant) Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_PRODUCT_AGE_COLOR_IMAGE)
@AllArgsConstructor
public class ProductAgeColorImageController {

	private final ProductAgeColorImageServiceImpl productAgeColorImageService;

	/**
	 * Handles request to update the product quantity
	 * 
	 * @param productIDAndQuantityDTOs list of data transfer objects containing the
	 *                                 ProductAgeColorImageId and the product
	 *                                 quantity to be updated
	 * @return ResponseEntity<ApiResponse<Boolean>> for success returns ApiResponse
	 *         with true value, for failure it returns an error message as a
	 *         ApiResponse
	 */
	@PutMapping(Routes.EDIT_PRODUCT)
	public ResponseEntity<ApiResponse<Boolean>> updateProductVariantQuantity(
			@RequestBody List<ProductIDAndQuantityDTO> productIDAndQuantityDTOs) {
		return new ResponseEntity<>(productAgeColorImageService.reduceQuantityOfProduct(productIDAndQuantityDTOs),
				HttpStatus.OK);
	}

	/**
	 * Handles request to edit the product variant details
	 * 
	 * @param data  data transfer object of the product variant
	 * @param image image to be updated
	 * @return ResponseEntity<ApiResponse<Boolean>> for success returns ApiResponse
	 *         with true value, for failure it returns an error message as a
	 *         ApiResponse
	 */
	@PutMapping(value = Routes.EDIT_PRODUCT_VARIANT, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE,
			MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<ApiResponse<Boolean>> updateProductAgeColorImage(
			@RequestPart("data") ProductAgeColorImageDTO data,
			@RequestPart(value = "image", required = false) MultipartFile image) {

		return new ResponseEntity<>(productAgeColorImageService.updateProductAgeColorImage(data, image), HttpStatus.OK);
	}

	/**
	 * Handles request to soft delete the product variant and change the Active
	 * status of the product
	 * 
	 * @param productAgeColorImageId Id of the product variant
	 * @return ResponseEntity<ApiResponse<Boolean>> for success returns ApiResponse
	 *         with true value, for failure it returns an error message as a
	 *         ApiResponse
	 */
	@DeleteMapping(Routes.DELETE_PRODUCT_VARIANT)
	public ResponseEntity<ApiResponse<Boolean>> deleteProductAgeColorImage(@RequestParam int productAgeColorImageId) {
		return new ResponseEntity<>(productAgeColorImageService.deleteProductAgeColorImage(productAgeColorImageId),
				HttpStatus.OK);
	}
}
