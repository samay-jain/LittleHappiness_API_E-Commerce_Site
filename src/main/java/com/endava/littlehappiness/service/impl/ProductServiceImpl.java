package com.endava.littlehappiness.service.impl;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.entities.Images;
import com.endava.littlehappiness.entities.Product;
import com.endava.littlehappiness.entities.ProductAgeColorImage;
import com.endava.littlehappiness.entities.Retailer;
import com.endava.littlehappiness.enums.IsActiveStatus;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.mapper.CategoryMapper;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.ImageUtil;
import com.endava.littlehappiness.repositories.ProductRepository;
import com.endava.littlehappiness.service.ProductService;
import com.endava.littlehappiness.service.impl.helper.ProductServiceHelper;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * process all the requests related to the product entity and handles the
 * product related data into the database It implements the ProductService
 * interface
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
	private final ProductRepository productRepository;
	private final ProductMapper productMapper;
	private final CategoryMapper categoryMapper;
	private final ColorsMapper colorsMapper;
	private final AgeMapper ageMapper;
	private final ProductAgeColorImageMapper productAgeColorImageMapper;

	private final UserHelperServiceImpl userHelperService;
	private final ProductServiceHelper productServiceHelper;

	/**
	 * Fetches all the products from the repository and returns all of them as a
	 * list
	 * 
	 * @return ApiResponse<List<ProductDTO> - for success ApiResponse of List of all
	 *         products in the repository - for failure ApiResponse containing an
	 *         error message.
	 */
	@Override
	public ApiResponse<List<ProductDTO>> getAllProducts() {
		List<Product> productsList = productRepository.findAll();
		if (productsList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_NOT_FOUND.getValue());

		List<ProductDTO> productDTOs = productsList.stream()
				.filter(product -> product.getIsActiveStatus() == IsActiveStatus.ACTIVE)
				.map(productServiceHelper::convertProductToProductDTO).toList();
		return ApiResponse.success(ConstantLiterals.PRODUCTS_FETCHED_SUCCESS.getValue(), productDTOs);
	}

	/**
	 * The method provides the specific product data fetched from the product
	 * repository.
	 * 
	 * @param id productId is the unique identifier for the product
	 * @return ApiResponse<ProductDTO> - for success ApiResponse containing the
	 *         fetched product data object - for failure ApiResponse containing an
	 *         error message.
	 */
	@Override
	public ApiResponse<ProductDTO> getProduct(long id) {

		Optional<Product> fetchedProduct = productRepository.findById(id);
		Product product;
		if (fetchedProduct.isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_NOT_FOUND.getValue());
		else {
			product = fetchedProduct.get();
		}

		ProductDTO productDTO = productServiceHelper.convertProductToProductDTO(product);
		return ApiResponse.success(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue(), productDTO);
	}

	/**
	 * It saves the product data object into the product entity in the database
	 * 
	 * @param productDTO productDTO is product data object to be saved in the
	 *                   database
	 * @param imageFile  imageFile is the MultipartFile containing image to be saved
	 *                   in the database along with product data
	 * @return ApiResponse<Boolean> - for success ApiResponse containing saved
	 *         product data object - for failure ApiResponse containing an error
	 *         message
	 */
	@Override
	public ApiResponse<Boolean> addProduct(ProductDTO productDTO, MultipartFile[] imageFiles) {
		long retailerId = userHelperService.getRetailerId();

		if (retailerId == 0)
			return ApiResponse.failure(ConstantLiterals.RETAILER_NOT_FOUND.getValue());

		if (Optional.ofNullable(productDTO).isEmpty() || Optional.ofNullable(imageFiles).isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_SAVE_FAIL.getValue());

		Product product = productMapper.toProduct(productDTO);

		product.setCategories(productDTO.getCategories().stream().map(categoryMapper::toCategory).toList());

		ArrayList<Product> productList = new ArrayList<>();
		productList.add(product);
		product.getCategories().forEach(category -> category.setProducts(productList));

		Retailer retailer = new Retailer();
		retailer.setId(retailerId);
		product.setRetailer(retailer);
		product.setCreatedBy(retailerId);
		product.setCreatedOn(LocalDateTime.now());
		product.setIsActiveStatus(IsActiveStatus.ACTIVE);

		List<ProductAgeColorImage> productAgeColorImages = new ArrayList<>();
		for (int i = 0; i < productDTO.getProductAgeColorImages().size(); i++) {
			ProductAgeColorImageDTO productItem = productDTO.getProductAgeColorImages().get(i);
			ProductAgeColorImage productAgeColorImage = productAgeColorImageMapper.toProductAgeColorImage(productItem);

			productAgeColorImage.setAge(ageMapper.toAge(productItem.getAge()));
			productAgeColorImage.setColors(colorsMapper.toColors(productItem.getColors()));

			if (i < imageFiles.length) {
				MultipartFile imageFile = imageFiles[i];
				Images image = new Images();
				image.setName(imageFile.getOriginalFilename());
				image.setType(imageFile.getContentType());
				try {
					image.setImage(ImageUtil.compressImage(imageFile.getBytes()));
				} catch (IOException e) {
					return ApiResponse.failure(ConstantLiterals.UNABLE_TO_UPLOAD_IMAGE.getValue());
				}
				image.setProductAgeColorImage(productAgeColorImage);
				productAgeColorImage.setImage(image);
			}
			productAgeColorImage.setIsActiveStatus(IsActiveStatus.ACTIVE);
			productAgeColorImage.setProduct(product);

			productAgeColorImages.add(productAgeColorImage);
		}
		product.setProductAgeColorImages(productAgeColorImages);
		productRepository.save(product).getId();
		
		return ApiResponse.success(ConstantLiterals.PRODUCT_SAVED_SUCCESS.getValue(), true);
	}

	/**
	 * Modifies and updates product related data into the repository
	 * 
	 * @param productDTO productDTO contains all the data to be updated
	 * @return ApiResponse<Boolean> - for success ApiResponse containing true value.
	 *         - for failure ApiResponse containing an error message.
	 */
	@Override
	public ApiResponse<Boolean> editProduct(ProductDTO productDTO) {
		if (Optional.ofNullable(productDTO).isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue());

		long retailerId = userHelperService.getRetailerId();
		if (retailerId == 0)
			return ApiResponse.failure(ConstantLiterals.RETAILER_NOT_FOUND.getValue());

		Product product = productMapper.toProduct(productDTO);

		Optional<Product> fetchedProduct = productRepository.findById(productDTO.getId());
		if (fetchedProduct.isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue());

		product.setRetailer(fetchedProduct.get().getRetailer());
		product.setCreatedBy(fetchedProduct.get().getCreatedBy());
		product.setCreatedOn(fetchedProduct.get().getCreatedOn());
		product.setIsActiveStatus(IsActiveStatus.ACTIVE);
		product.setUpdatedOn(LocalDateTime.now());
		product.setUpdatedBy(retailerId);

		product.setCategories(productDTO.getCategories().stream().map(categoryMapper::toCategory).toList());
		ArrayList<Product> productList = new ArrayList<>();
		productList.add(product);

		if (Optional.ofNullable(product.getCategories()).isPresent()) {
			product.getCategories().forEach(category -> {
				if (Optional.ofNullable(category).isPresent())
					category.setProducts(productList);
			});
		}

		Product savedProduct = productRepository.save(product);
		
		
		if (savedProduct.getId() == 0)
			return ApiResponse.failure(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue());
		else
			return ApiResponse.success(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), true);
	}

	/**
	 * Changes the isActiveStatus of the product to INACTIVE which indicates soft
	 * delete
	 * 
	 * @param productId Id of the product to be soft deleted
	 * @return ApiResponse<Boolean> ApiResponse of boolean value based on the
	 *         execution output of the method
	 */
	@Override
	public ApiResponse<Boolean> deleteProduct(long productId) {

		Optional<Product> product = productRepository.findById(productId);
		if (product.isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_NOT_FOUND.getValue());

		product.get().setUpdatedOn(LocalDateTime.now());
		product.get().setUpdatedBy(product.get().getRetailer().getId());
		product.get().setStatus(IsActiveStatus.INACTIVE);

		productRepository.save(product.get());

		return ApiResponse.success(ConstantLiterals.PRODUCT_DELETED_SUCCESS.getValue(), true);
	}

	/**
	 * Fetched all the products added by the retailer from the repository
	 * 
	 * @return ApiResponse<List<ProductDTO>> - for success ApiResponse containing
	 *         List of ProductDTOs. - for failure ApiResponse containing an error
	 *         message.
	 */
	@Override
	public ApiResponse<List<ProductDTO>> getAllProductsAddedByRetailer() {

		long retailerId = userHelperService.getRetailerId();

		List<Product> allProducts = productRepository.findAllByRetailerId(retailerId);
		if (allProducts.isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_NOT_FOUND.getValue());

		List<ProductDTO> allProductDTOs = allProducts.stream()
				.filter(product -> product.getIsActiveStatus() == IsActiveStatus.ACTIVE)
				.map(productServiceHelper::convertProductToProductDTO).toList();

		return ApiResponse.success(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue(), allProductDTOs);
	}

}
