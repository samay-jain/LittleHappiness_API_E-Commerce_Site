package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.dtos.CategoryDTO;
import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.dtos.ImagesDTO;
import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.entities.Age;
import com.endava.littlehappiness.entities.Category;
import com.endava.littlehappiness.entities.Colors;
import com.endava.littlehappiness.entities.Images;
import com.endava.littlehappiness.entities.Product;
import com.endava.littlehappiness.entities.ProductAgeColorImage;
import com.endava.littlehappiness.entities.Retailer;
import com.endava.littlehappiness.entities.Review;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.enums.IsActiveStatus;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.mapper.CategoryMapper;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.mapper.ImagesMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.mapper.RetailerMapper;
import com.endava.littlehappiness.mapper.ReviewMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.ImageUtil;
import com.endava.littlehappiness.repositories.ProductRepository;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {
	@Mock
	private ProductRepository productRepository;
	@Mock
	private UsersMapper usersMapper;
	@Mock
	private ProductMapper productMapper;
	@Mock
	private CategoryMapper categoryMapper;
	@Mock
	private RetailerMapper retailerMapper;
	@Mock
	private ImagesMapper imagesMapper;
	@Mock
	private ColorsMapper colorsMapper;
	@Mock
	private AgeMapper ageMapper;
	@Mock
	private ProductAgeColorImageMapper productAgeColorImageMapper;
	@Mock
	private ReviewMapper reviewMapper;
	@Mock
	private UserHelperServiceImpl userHelperService;
	@Mock
	private ImageUtil imageUtil;

	@InjectMocks
	private ProductServiceImpl productService;

	private ProductDTO productDTO;
	private Product product;
	private Category category;
	private Retailer retailer;
	private ProductAgeColorImageDTO productAgeColorImageDTO;
	private ProductAgeColorImage productAgeColorImage;

	@BeforeEach
	void setUp() {

		productDTO = new ProductDTO();
		productDTO.setCategories(List.of(new CategoryDTO()));
		productDTO.setProductAgeColorImages(new ArrayList<>());

		product = new Product();
		product.setCategories(new ArrayList<>());

		category = new Category();

		retailer = new Retailer();
		retailer.setId(1L);

		productAgeColorImageDTO = new ProductAgeColorImageDTO();
		productAgeColorImage = new ProductAgeColorImage();

		ProductAgeColorImageDTO productImageDTO = new ProductAgeColorImageDTO();
		productImageDTO.setIsActiveStatus(IsActiveStatus.ACTIVE);
		productDTO.getProductAgeColorImages().add(productImageDTO);
		productDTO.setIsActiveStatus(IsActiveStatus.ACTIVE);

	}

	@Test
	void testGetProductSuccess() {
		long productId = 1L;

		product = mock(Product.class);
		productDTO = new ProductDTO();

		productAgeColorImage = mock(ProductAgeColorImage.class);
		productAgeColorImageDTO = new ProductAgeColorImageDTO();

		Age age = mock(Age.class);
		Colors colors = mock(Colors.class);
		Images images = mock(Images.class);
		Review review = mock(Review.class);
		ReviewDTO reviewDTO = new ReviewDTO();

		when(productRepository.findById(productId)).thenReturn(Optional.of(product));
		when(productMapper.toProductDTO(product)).thenReturn(productDTO);
		when(product.getCategories()).thenReturn(Collections.emptyList());
		when(product.getRetailer()).thenReturn(mock(Retailer.class));
		when(product.getProductAgeColorImages()).thenReturn(List.of(productAgeColorImage));

		when(productAgeColorImageMapper.toProductAgeColorImageDTO(productAgeColorImage))
				.thenReturn(productAgeColorImageDTO);
		when(productAgeColorImage.getAge()).thenReturn(age);
		when(productAgeColorImage.getColors()).thenReturn(colors);
		when(productAgeColorImage.getImage()).thenReturn(images);
		when(productAgeColorImage.getReviews()).thenReturn(List.of(review));

		when(ageMapper.toAgeDTO(age)).thenReturn(new AgeDTO());
		when(colorsMapper.toColorsDTO(colors)).thenReturn(new ColorsDTO());
		when(imagesMapper.toImagesDTO(images)).thenReturn(new ImagesDTO());
		when(reviewMapper.toReviewDTO(review)).thenReturn(reviewDTO);
		when(review.getImages()).thenReturn(images);
		when(imagesMapper.toImagesDTO(images)).thenReturn(new ImagesDTO());

		ApiResponse<ProductDTO> response = productService.getProduct(productId);

		assertTrue(response.success());
		assertNotNull(response.data());
		assertEquals(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue(), response.message());
		assertEquals(1, response.data().getProductAgeColorImages().size());

		verify(productRepository, times(1)).findById(productId);
		verify(productMapper, times(1)).toProductDTO(product);
		verify(productAgeColorImageMapper, times(1)).toProductAgeColorImageDTO(productAgeColorImage);
		verify(ageMapper, times(1)).toAgeDTO(age);
		verify(colorsMapper, times(1)).toColorsDTO(colors);
		verify(imagesMapper, times(2)).toImagesDTO(images);
		verify(reviewMapper, times(1)).toReviewDTO(review);
	}

	@Test
	void testGetProductFailureProductNotFound() {
		long productId = 1L;

		when(productRepository.findById(productId)).thenReturn(Optional.empty());

		ApiResponse<ProductDTO> response = productService.getProduct(productId);

		assertFalse(response.success());
		assertNull(response.data());
		assertEquals(ConstantLiterals.PRODUCT_NOT_FOUND.getValue(), response.message());

		verify(productRepository, times(1)).findById(productId);
		verifyNoInteractions(productMapper);
	}

	@Test
	void testAddProductSuccess() throws IOException {
		when(userHelperService.getRetailerId()).thenReturn(1L);

		when(productMapper.toProduct(productDTO)).thenReturn(product);

		when(categoryMapper.toCategory(any())).thenReturn(category);

		productDTO.setProductAgeColorImages(List.of(productAgeColorImageDTO));

		when(productAgeColorImageMapper.toProductAgeColorImage(productAgeColorImageDTO))
				.thenReturn(productAgeColorImage);

		Age age = new Age();
		Colors colors = new Colors();
		when(ageMapper.toAge(any())).thenReturn(age);
		when(colorsMapper.toColors(any())).thenReturn(colors);

		MultipartFile imageFile = mock(MultipartFile.class);
		when(imageFile.getOriginalFilename()).thenReturn("image.jpg");
		when(imageFile.getContentType()).thenReturn("image/jpeg");
		when(imageFile.getBytes()).thenReturn(new byte[] { 1, 2, 3 });

		ApiResponse<Boolean> response = productService.addProduct(productDTO, new MultipartFile[] { imageFile });

		assertTrue(response.success());
		assertTrue(response.data());
		assertEquals(ConstantLiterals.PRODUCT_SAVED_SUCCESS.getValue(), response.message());

		verify(productRepository, times(1)).save(any(Product.class));
	}

	@Test
	void testAddProductFailureRetailerNotFound() {
		when(userHelperService.getRetailerId()).thenReturn(0L);

		MultipartFile imageFile = mock(MultipartFile.class);

		ApiResponse<Boolean> response = productService.addProduct(productDTO, new MultipartFile[] { imageFile });

		assertFalse(response.success());
		assertNull(response.data());
		assertEquals(ConstantLiterals.RETAILER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testAddProductFailureImageInputNull() {
		when(userHelperService.getRetailerId()).thenReturn(1L);

		ApiResponse<Boolean> response = productService.addProduct(productDTO, null);

		assertFalse(response.success());
		assertNull(response.data());
		assertEquals(ConstantLiterals.PRODUCT_SAVE_FAIL.getValue(), response.message());
	}

	@Test
	void testAddProductFailureImageUploadError() throws IOException {
		MultipartFile imageFile = mock(MultipartFile.class);
		when(imageFile.getOriginalFilename()).thenReturn("image.jpg");
		when(imageFile.getContentType()).thenReturn("image/jpeg");
		when(imageFile.getBytes()).thenThrow(new IOException("File error"));

		when(userHelperService.getRetailerId()).thenReturn(1L);

		when(productMapper.toProduct(productDTO)).thenReturn(product);
		when(categoryMapper.toCategory(any())).thenReturn(category);
		when(productAgeColorImageMapper.toProductAgeColorImage(any(ProductAgeColorImageDTO.class)))
				.thenReturn(productAgeColorImage);

		ProductAgeColorImageDTO productImageDTO = new ProductAgeColorImageDTO();
		productDTO.setProductAgeColorImages(Collections.singletonList(productImageDTO));

		ApiResponse<Boolean> response = productService.addProduct(productDTO, new MultipartFile[] { imageFile });

		assertFalse(response.success());
		assertEquals(ConstantLiterals.UNABLE_TO_UPLOAD_IMAGE.getValue(), response.message());

		verify(productRepository, never()).save(any(Product.class));
	}

	@Test
	void testGetAllProductsSuccess() {
		Users user = new Users();
		user.setId(1L);

		UsersDTO userDTO = new UsersDTO();
		userDTO.setId(1L);

		when(usersMapper.toUsersDTO(user)).thenReturn(userDTO);

		Review review = new Review();
		review.setId(1L);
		review.setUser(user);

		ReviewDTO reviewDTO = new ReviewDTO();
		reviewDTO.setId(1L);

		when(reviewMapper.toReviewDTO(any())).thenReturn(reviewDTO);
		productAgeColorImage = new ProductAgeColorImage();
		productAgeColorImage.setIsActiveStatus(IsActiveStatus.ACTIVE);
		productAgeColorImage.setReviews(List.of(review));

		productAgeColorImageDTO = new ProductAgeColorImageDTO();
		when(productAgeColorImageMapper.toProductAgeColorImageDTO(any())).thenReturn(productAgeColorImageDTO);

		product = new Product();
		product.setId(1L);
		product.setIsActiveStatus(IsActiveStatus.ACTIVE);
		product.setCategories(List.of(new Category()));
		product.setProductAgeColorImages(List.of(productAgeColorImage));

		productDTO = new ProductDTO();
		productDTO.setId(1L);

		when(productMapper.toProductDTO(product)).thenReturn(productDTO);
		when(productRepository.findAll()).thenReturn(List.of(product));

		ApiResponse<List<ProductDTO>> response = productService.getAllProducts();

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCTS_FETCHED_SUCCESS.getValue(), response.message());
		assertNotNull(response.data());
		assertEquals(1, response.data().size());

		verify(productRepository, times(1)).findAll();
		verify(productMapper, times(1)).toProductDTO(product);
		verify(reviewMapper, atLeastOnce()).toReviewDTO(any());
		verify(usersMapper, atLeastOnce()).toUsersDTO(any());
	}

	@Test
	void testGetAllProductsNoProductsFound() {
		when(productRepository.findAll()).thenReturn(Collections.emptyList());

		ApiResponse<List<ProductDTO>> response = productService.getAllProducts();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_NOT_FOUND.getValue(), response.message());
		assertNull(response.data());

		verify(productRepository, times(1)).findAll();
		verifyNoInteractions(productMapper, categoryMapper, productAgeColorImageMapper);
	}

	@Test
	void testEditProductSuccess() {
		when(userHelperService.getRetailerId()).thenReturn(1L);
		productDTO.setId(1L);
		productDTO.setCategories(List.of(new CategoryDTO()));
		product.setCategories(List.of(category));
		Product existingProduct = new Product();
		existingProduct.setId(1L);
		existingProduct.setRetailer(new Retailer());
		existingProduct.setCreatedBy(1L);
		existingProduct.setCreatedOn(LocalDateTime.now());
		existingProduct.setIsActiveStatus(IsActiveStatus.ACTIVE);

		Product updatedProduct = new Product();
		updatedProduct.setId(1L);
		updatedProduct.setRetailer(existingProduct.getRetailer());
		updatedProduct.setCreatedBy(existingProduct.getCreatedBy());
		updatedProduct.setCreatedOn(existingProduct.getCreatedOn());
		updatedProduct.setIsActiveStatus(IsActiveStatus.ACTIVE);
		updatedProduct.setUpdatedBy(1L);
		updatedProduct.setUpdatedOn(LocalDateTime.now());

		when(productMapper.toProduct(productDTO)).thenReturn(updatedProduct);
		when(productRepository.findById(productDTO.getId())).thenReturn(Optional.of(existingProduct));
		when(productRepository.save(updatedProduct)).thenReturn(updatedProduct);

		ApiResponse<Boolean> response = productService.editProduct(productDTO);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), response.message());
		assertTrue(response.data());

		verify(productRepository, times(1)).findById(productDTO.getId());
		verify(productRepository, times(1)).save(updatedProduct);
	}

	@Test
	void testEditProductFailureProductInputNull() {
		ApiResponse<Boolean> response = productService.editProduct(null);

		assertFalse(response.success());
		assertNull(response.data());
		assertEquals(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue(), response.message());
	}

	@Test
	void testEditProductFailureProductNotFound() {
		when(userHelperService.getRetailerId()).thenReturn(1L);
		productDTO.setId(1L);
		productDTO.setCategories(List.of(new CategoryDTO()));

		when(productMapper.toProduct(productDTO)).thenReturn(new Product());
		when(productRepository.findById(productDTO.getId())).thenReturn(Optional.empty());

		ApiResponse<Boolean> response = productService.editProduct(productDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue(), response.message());
		assertNull(response.data());

		verify(productRepository, times(1)).findById(productDTO.getId());
	}

	@Test
	void testDeleteProductSuccess() {
		long productId = 1L;
		Product mockProduct = new Product();
		Retailer mockRetailer = new Retailer();
		mockRetailer.setId(100L);
		mockProduct.setRetailer(mockRetailer);

		when(productRepository.findById(productId)).thenReturn(Optional.of(mockProduct));
		when(productRepository.save(any(Product.class))).thenReturn(mockProduct);

		ApiResponse<Boolean> response = productService.deleteProduct(productId);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCT_DELETED_SUCCESS.getValue(), response.message());
		verify(productRepository).save(mockProduct);
	}

	@Test
	void testDeleteProductFailureProductNotFound() {
		long productId = 1L;

		when(productRepository.findById(productId)).thenReturn(Optional.empty());

		ApiResponse<Boolean> response = productService.deleteProduct(productId);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_NOT_FOUND.getValue(), response.message());
		verify(productRepository, never()).save(any(Product.class));
	}

	@Test
	void testGetAllProductsAddedByRetailerSuccess() {
		long retailerId = 1L;

		when(userHelperService.getRetailerId()).thenReturn(retailerId);

		category = new Category();
		category.setId(1L);

		CategoryDTO categoryDTO = new CategoryDTO();
		categoryDTO.setId(1L);

		productAgeColorImage = new ProductAgeColorImage();
		productAgeColorImage.setIsActiveStatus(IsActiveStatus.ACTIVE);
		productAgeColorImage.setAge(new Age());
		productAgeColorImage.setColors(new Colors());
		productAgeColorImage.setImage(new Images());

		productAgeColorImageDTO = new ProductAgeColorImageDTO();
		productAgeColorImageDTO.setAge(new AgeDTO());
		productAgeColorImageDTO.setColors(new ColorsDTO());

		ImagesDTO imagesDTO = new ImagesDTO();
		imagesDTO.setImage(new byte[] { 1, 2, 3 });

		when(imagesMapper.toImagesDTO(any())).thenReturn(imagesDTO);
		when(categoryMapper.toCategoryDTO(any())).thenReturn(categoryDTO);
		when(ageMapper.toAgeDTO(any())).thenReturn(new AgeDTO());
		when(colorsMapper.toColorsDTO(any())).thenReturn(new ColorsDTO());
		when(productAgeColorImageMapper.toProductAgeColorImageDTO(any())).thenReturn(productAgeColorImageDTO);
		when(productMapper.toProductDTO(any())).thenAnswer(invocation -> {
			product = invocation.getArgument(0);
			ProductDTO dto = new ProductDTO();
			dto.setId(product.getId());
			dto.setCategories(List.of(categoryDTO));
			dto.setProductAgeColorImages(List.of(productAgeColorImageDTO));
			return dto;
		});

		Product mockProduct = new Product();
		mockProduct.setId(1L);
		mockProduct.setIsActiveStatus(IsActiveStatus.ACTIVE);
		mockProduct.setCategories(List.of(category));
		mockProduct.setProductAgeColorImages(List.of(productAgeColorImage));

		when(productRepository.findAllByRetailerId(retailerId)).thenReturn(List.of(mockProduct));

		ApiResponse<List<ProductDTO>> response = productService.getAllProductsAddedByRetailer();

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCT_FETCHED_SUCCESS.getValue(), response.message());
		assertFalse(response.data().isEmpty());
		assertEquals(1, response.data().size());
		assertFalse(response.data().get(0).getCategories().isEmpty());
		assertFalse(response.data().get(0).getProductAgeColorImages().isEmpty());

		verify(productRepository).findAllByRetailerId(retailerId);
		verify(productMapper, times(1)).toProductDTO(any());
		verify(categoryMapper, atLeastOnce()).toCategoryDTO(any());
		verify(productAgeColorImageMapper, atLeastOnce()).toProductAgeColorImageDTO(any());
		verify(ageMapper, atLeastOnce()).toAgeDTO(any());
		verify(colorsMapper, atLeastOnce()).toColorsDTO(any());
		verify(imagesMapper, atLeastOnce()).toImagesDTO(any());
	}

	@Test
	void testGetAllProductsAddedByRetailerFailureNoProductsFound() {
		long retailerId = 1L;
		when(userHelperService.getRetailerId()).thenReturn(retailerId);

		when(productRepository.findAllByRetailerId(retailerId)).thenReturn(Collections.emptyList());

		ApiResponse<List<ProductDTO>> response = productService.getAllProductsAddedByRetailer();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_NOT_FOUND.getValue(), response.message());
		assertNull(response.data());

		verify(productRepository).findAllByRetailerId(retailerId);
	}
}
