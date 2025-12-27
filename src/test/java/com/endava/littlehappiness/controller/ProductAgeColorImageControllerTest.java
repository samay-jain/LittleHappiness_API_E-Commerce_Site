package com.endava.littlehappiness.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductIDAndQuantityDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ProductAgeColorImageServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

@ExtendWith(MockitoExtension.class)
class ProductAgeColorImageControllerTest {

	private MockMvc mockMvc;

	@Mock
	private ProductAgeColorImageServiceImpl productAgeColorImageService;

	@InjectMocks
	private ProductAgeColorImageController productAgeColorImageController;
	private ProductAgeColorImageDTO productAgeColorImageDTO;
	private ObjectMapper objectMapper;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(productAgeColorImageController).build();
		objectMapper = new ObjectMapper();
		productAgeColorImageDTO = new ProductAgeColorImageDTO();
		productAgeColorImageDTO.setId(1);
	}

	@Test
	void testUpdateProductVariantQuantity() throws Exception {

		ProductIDAndQuantityDTO productIDAndQuantityDTO = new ProductIDAndQuantityDTO();
		productIDAndQuantityDTO.setChangedQuantity(2);
		productIDAndQuantityDTO.setProductAgeColorImageId(1);

		List<ProductIDAndQuantityDTO> productIDAndQuantityDTOs = Arrays.asList(productIDAndQuantityDTO,
				productIDAndQuantityDTO);

		ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), true);

		when(productAgeColorImageService.reduceQuantityOfProduct(productIDAndQuantityDTOs)).thenReturn(response);

		mockMvc.perform(put(Routes.REQUEST_MAPPING_PRODUCT_AGE_COLOR_IMAGE + Routes.EDIT_PRODUCT)
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(productIDAndQuantityDTOs))).andExpect(status().isOk());
	}

	@Test
	void testUpdateProductAgeColorImageTest() throws Exception {
		MockMultipartFile dataFile = new MockMultipartFile("data", "", "application/json",
				"{\"yourField\":\"yourValue\"}".getBytes());
		MockMultipartFile imageFile = new MockMultipartFile("image", "image.jpg", "image/jpeg",
				"imageContent".getBytes());

		when(productAgeColorImageService.updateProductAgeColorImage(any(ProductAgeColorImageDTO.class),
				any(MultipartFile.class))).thenReturn(ApiResponse.success(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), true));

		mockMvc.perform(multipart(Routes.REQUEST_MAPPING_PRODUCT_AGE_COLOR_IMAGE + Routes.EDIT_PRODUCT_VARIANT)
				.file(dataFile).file(imageFile).with(request -> {
					request.setMethod("PUT");
					return request;
				}).contentType(MediaType.MULTIPART_FORM_DATA_VALUE)).andExpect(status().isOk());
	}

	@Test
	void testDeleteProductAgeColorImage() throws Exception {
		long productAgeColorImageId = 1;
		ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.PRODUCT_DELETED_SUCCESS.getValue(), true);
		when(productAgeColorImageService.deleteProductAgeColorImage(productAgeColorImageId)).thenReturn(response);
		mockMvc.perform(delete(Routes.REQUEST_MAPPING_PRODUCT_AGE_COLOR_IMAGE+Routes.DELETE_PRODUCT_VARIANT)
                .param("productAgeColorImageId", String.valueOf(productAgeColorImageId)))
                .andExpect(status().isOk());
	}

}
