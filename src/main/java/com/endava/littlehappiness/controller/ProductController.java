package com.endava.littlehappiness.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ProductServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * Handles all the API Calls requests related to the Product Entity and provides
 * various methods to interact with the Product Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_PRODUCT)
@RequiredArgsConstructor
public class ProductController {

	private final ProductServiceImpl productService;

	/**
	 * Handles request to get a specific product information using the productId
	 * 
	 * @param id productId of the product to be fetched
	 * @return ResponseEntity<ApiResponse<ProductDTO>> response containing the
	 *         ApiResponse
	 */
	@GetMapping(Routes.GET_PRODUCT_BY_ID)
	public ResponseEntity<ApiResponse<ProductDTO>> getProduct(@PathVariable int id) {
		return new ResponseEntity<>(productService.getProduct(id), HttpStatus.OK);
	}

	/**
	 * Handles request to add a new product in the system
	 * 
	 * @param productDTO product data object containing the complete product related
	 *                   data
	 * @param imageFile  image of the product
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PostMapping(Routes.ADD_NEW_PRODUCT)
	public ResponseEntity<ApiResponse<Boolean>> addProduct(@RequestPart ProductDTO productDTO,
			@RequestPart MultipartFile[] imageFile) {
		return new ResponseEntity<>(productService.addProduct(productDTO, imageFile), HttpStatus.OK);
	}

	/**
	 * Handles request to get all the products saved in the system
	 * 
	 * @return ResponseEntity<ApiResponse<List<ProductDTO>>> response containing the
	 *         ApiResponse
	 */
	@GetMapping(path = Routes.ALL)
	public ResponseEntity<ApiResponse<List<ProductDTO>>> fetchAllProducts() {
		return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
	}

	/**
	 * handles request to edit or update product data in the system
	 * 
	 * @param productDTO updated data of the product
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PutMapping(path = Routes.EDIT_PRODUCT)
	public ResponseEntity<ApiResponse<Boolean>> editProductDetails(@RequestBody ProductDTO productDTO) {
		return new ResponseEntity<>(productService.editProduct(productDTO), HttpStatus.OK);
	}

	/**
	 * handles request to delete the user
	 * 
	 * @param id id of the user to be deleted
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@DeleteMapping
	public ResponseEntity<ApiResponse<Boolean>> deleteProduct(@RequestParam long id) {
		return new ResponseEntity<>(productService.deleteProduct(id), HttpStatus.OK);
	}

	/**
	 * handles request to fetch all the products added by a retailer
	 * 
	 * @return ResponseEntity<ApiResponse<List<ProductDTO>>> response containing the
	 *         list of ProductDTO
	 */
	@GetMapping(Routes.GET_ALL_PRODUCTS_ADDED_BY_RETAILER)
	public ResponseEntity<ApiResponse<List<ProductDTO>>> getAllProductsAddedByRetailer() {
		return new ResponseEntity<>(productService.getAllProductsAddedByRetailer(), HttpStatus.OK);
	}

}
