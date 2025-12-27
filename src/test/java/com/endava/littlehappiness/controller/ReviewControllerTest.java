package com.endava.littlehappiness.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ReviewServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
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

@ExtendWith(MockitoExtension.class)
class ReviewControllerTest {

	private MockMvc mockMvc;

	@Mock
	private ReviewServiceImpl reviewService;

	@InjectMocks
	private ReviewController reviewController;

	private ObjectMapper objectMapper;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(reviewController).build();
		objectMapper = new ObjectMapper();
	}

	@Test
	void testAddNewReview() throws Exception {
		ReviewDTO reviewDTO = new ReviewDTO();
		MockMultipartFile imageFile = new MockMultipartFile("imageFile", "image.jpg", "image/jpeg", new byte[10]);
		MockMultipartFile reviewJson = new MockMultipartFile("reviewDTO", "review.json", "application/json",
				objectMapper.writeValueAsBytes(reviewDTO));
		ApiResponse<Boolean> response = ApiResponse.success(ConstantLiterals.REVIEW_ADDED_SUCCESS.getValue(), true);
		when(reviewService.addNewReview(any(ReviewDTO.class), any())).thenReturn(response);

		mockMvc.perform(multipart(Routes.REQUEST_MAPPING_REVIEW + Routes.ADD_REVIEW).file(imageFile).file(reviewJson)
				.contentType(MediaType.MULTIPART_FORM_DATA)).andExpect(status().isOk())
				.andExpect(jsonPath("$.success").value(true))
				.andExpect(jsonPath("$.message").value(ConstantLiterals.REVIEW_ADDED_SUCCESS.getValue()));
	}
}