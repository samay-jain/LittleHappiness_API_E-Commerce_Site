package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductIDAndQuantityDTO;
import com.endava.littlehappiness.entities.Images;
import com.endava.littlehappiness.entities.ProductAgeColorImage;
import com.endava.littlehappiness.enums.IsActiveStatus;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.ImagesRepository;
import com.endava.littlehappiness.repositories.ProductAgeColorImageRepository;

@ExtendWith(MockitoExtension.class)
class ProductAgeColorImageServiceImplTest {

	@Mock
	private ProductAgeColorImageRepository productAgeColorImageRepository;
	@Mock
	private ImagesRepository imagesRepository;
	@Mock
	private AgeMapper ageMapper;
	@Mock
	private ColorsMapper colorsMapper;
	@Mock
	private ProductMapper productMapper;
	@Mock
	private ProductAgeColorImageMapper productAgeColorImageMapper;

	@InjectMocks
	private ProductAgeColorImageServiceImpl productAgeColorImageService;

	private ProductAgeColorImage productVariant;
	private ProductIDAndQuantityDTO productIDAndQuantityDTO;

	@BeforeEach
	void setUp() {
		productVariant = new ProductAgeColorImage();
		productVariant.setId(1L);
		productVariant.setQuantity(10);
		productVariant.setIsActiveStatus(IsActiveStatus.ACTIVE);
		productVariant.setImage(new Images());

		productIDAndQuantityDTO = new ProductIDAndQuantityDTO();
		productIDAndQuantityDTO.setProductAgeColorImageId(1L);
		productIDAndQuantityDTO.setChangedQuantity(2);
	}

	@Test
	void testReduceQuantityOfProductSuccess() {
		List<ProductIDAndQuantityDTO> dtos = Arrays.asList(productIDAndQuantityDTO);

		when(productAgeColorImageRepository.findById(1L)).thenReturn(Optional.of(productVariant));
		when(productAgeColorImageRepository.save(any())).thenReturn(productVariant);

		ApiResponse<Boolean> response = productAgeColorImageService.reduceQuantityOfProduct(dtos);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), response.message());
		verify(productAgeColorImageRepository, times(1)).save(productVariant);
	}

	@Test
	void testReduceQuantityOfProductFailureNullInput() {
		ApiResponse<Boolean> response = productAgeColorImageService.reduceQuantityOfProduct(null);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testUpdateProductAgeColorImageAddNewSuccess() throws IOException {
		ProductAgeColorImageDTO dto = new ProductAgeColorImageDTO();
		dto.setId(0);
		dto.setQuantity(5);

		MultipartFile image = mock(MultipartFile.class);
		when(image.getBytes()).thenReturn(new byte[10]);
		when(image.getOriginalFilename()).thenReturn("image.jpg");
		when(image.getContentType()).thenReturn("image/jpeg");

		ProductAgeColorImage newProductVariant = new ProductAgeColorImage();
		newProductVariant.setId(1L);

		when(productAgeColorImageMapper.toProductAgeColorImage(dto)).thenReturn(newProductVariant);
		when(productAgeColorImageRepository.save(any())).thenReturn(newProductVariant);

		ApiResponse<Boolean> response = productAgeColorImageService.updateProductAgeColorImage(dto, image);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCT_VARIANT_ADDED_SUCCESS.getValue(), response.message());
		verify(productAgeColorImageRepository, times(1)).save(any());
	}

	@Test
	void testUpdateProductAgeColorImageFailureDTONullProductUpdateFail() {
		ApiResponse<Boolean> response = productAgeColorImageService.updateProductAgeColorImage(null, null);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue(), response.message());
	}

	@Test
	void testUpdateProductAgeColorImageUpdateExistingSuccess() throws IOException {
		ProductAgeColorImageDTO dto = new ProductAgeColorImageDTO();
		dto.setId(1L);
		dto.setQuantity(7);

		MultipartFile image = mock(MultipartFile.class);
		when(image.isEmpty()).thenReturn(false);
		when(image.getBytes()).thenReturn(new byte[10]);

		when(productAgeColorImageRepository.findById(1L)).thenReturn(Optional.of(productVariant));
		when(productAgeColorImageRepository.save(any())).thenReturn(productVariant);

		ApiResponse<Boolean> response = productAgeColorImageService.updateProductAgeColorImage(dto, image);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), response.message());
	}

	@Test
	void testUpdateProductAgeColorImageFailureProductNotFound() {
		ProductAgeColorImageDTO dto = new ProductAgeColorImageDTO();
		dto.setId(1L);

		when(productAgeColorImageRepository.findById(1L)).thenReturn(Optional.empty());

		ApiResponse<Boolean> response = productAgeColorImageService.updateProductAgeColorImage(dto, null);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testUpdateProductAgeColorImageFailureImageUploadError() throws IOException {
		ProductAgeColorImageDTO dto = new ProductAgeColorImageDTO();
		dto.setId(0);

		MultipartFile image = mock(MultipartFile.class);
		when(image.getBytes()).thenThrow(new IOException());
		when(productAgeColorImageMapper.toProductAgeColorImage(any(ProductAgeColorImageDTO.class)))
				.thenReturn(productVariant);

		ApiResponse<Boolean> response = productAgeColorImageService.updateProductAgeColorImage(dto, image);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.UNABLE_TO_UPLOAD_IMAGE.getValue(), response.message());
	}

	@Test
	void testUpdateProductAgeColorImageFailureProductVariantAddFailure() throws Exception {
		ProductAgeColorImageDTO dto = new ProductAgeColorImageDTO();
		dto.setId(0);

		MultipartFile image = mock(MultipartFile.class);
		when(image.getBytes()).thenReturn(new byte[10]);
		when(productAgeColorImageMapper.toProductAgeColorImage(any(ProductAgeColorImageDTO.class)))
				.thenReturn(productVariant);
		productVariant.setId(0);
		when(productAgeColorImageRepository.save(any(ProductAgeColorImage.class))).thenReturn(productVariant);

		ApiResponse<Boolean> response = productAgeColorImageService.updateProductAgeColorImage(dto, image);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_VARIANT_ADD_FAILURE.getValue(), response.message());
	}

	@Test
	void testDeleteProductAgeColorImageSuccess() {
		when(productAgeColorImageRepository.findById(1L)).thenReturn(Optional.of(productVariant));
		when(productAgeColorImageRepository.save(any())).thenReturn(productVariant);

		ApiResponse<Boolean> response = productAgeColorImageService.deleteProductAgeColorImage(1L);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.PRODUCT_DELETED_SUCCESS.getValue(), response.message());
	}

	@Test
	void testDeleteProductAgeColorImageFailureNotFound() {
		when(productAgeColorImageRepository.findById(1L)).thenReturn(Optional.empty());

		ApiResponse<Boolean> response = productAgeColorImageService.deleteProductAgeColorImage(1L);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.PRODUCT_NOT_FOUND.getValue(), response.message());
	}
}
