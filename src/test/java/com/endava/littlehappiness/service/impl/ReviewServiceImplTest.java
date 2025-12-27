package com.endava.littlehappiness.service.impl;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.entities.Review;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.mapper.OrdersMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ReviewMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.ReviewRepository;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
class ReviewServiceImplTest {

	@Mock
	private ReviewRepository reviewRepository;
	@Mock
	private ReviewMapper reviewMapper;
	@Mock
	private ProductAgeColorImageMapper productAgeColorImageMapper;
	@Mock
	private OrdersMapper ordersMapper;
	@Mock
	private MultipartFile imageFile;
	@Mock
	private UserHelperServiceImpl userHelperService;
	@InjectMocks
	private ReviewServiceImpl reviewService;

	private ReviewDTO reviewDTO;
	private Review review;
	private Users user;
	
	

	@BeforeEach
	void setUp() {
		reviewDTO = new ReviewDTO();
		review = new Review();
		review.setId(1L);
		review.setCreatedOn(LocalDateTime.now());

		user = new Users();
		user.setId(1L);
	}

	@Test
	void testAddNewReviewSuccess() throws IOException {
		when(userHelperService.getUserId()).thenReturn(user.getId());

		when(reviewMapper.toReview(reviewDTO)).thenReturn(review);
		when(imageFile.getOriginalFilename()).thenReturn("test.jpg");
		when(imageFile.getContentType()).thenReturn("image/jpeg");
		when(imageFile.getBytes()).thenReturn(new byte[] { 1, 2, 3 });
		when(reviewRepository.save(any(Review.class))).thenReturn(review);

		ApiResponse<Boolean> response = reviewService.addNewReview(reviewDTO, imageFile);

		assertTrue(response.success());
		assertTrue(response.data());
		assertEquals(ConstantLiterals.REVIEW_ADDED_SUCCESS.getValue(), response.message());
	}

	@Test
	void testAddNewReviewnullInput() {
		ApiResponse<Boolean> response = reviewService.addNewReview(null, null);
		assertFalse(response.success());
		assertEquals(ConstantLiterals.REVIEW_ADD_FAIL.getValue(), response.message());
	}

	@Test
	void testAddNewReviewUserNotFound() {
		user.setId(0);
		ApiResponse<Boolean> response = reviewService.addNewReview(reviewDTO, imageFile);
		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testAddNewReviewImageProcessingError() throws IOException {
		when(userHelperService.getUserId()).thenReturn(user.getId());

		when(reviewMapper.toReview(reviewDTO)).thenReturn(review);
		when(imageFile.getBytes()).thenThrow(new IOException());

		ApiResponse<Boolean> response = reviewService.addNewReview(reviewDTO, imageFile);
		assertFalse(response.success());
		assertEquals(ConstantLiterals.REVIEW_ADD_FAIL.getValue(), response.message());
	}

	@Test
	void testAddNewReviewSaveFailure() throws IOException {
		when(userHelperService.getUserId()).thenReturn(user.getId());

		when(reviewMapper.toReview(reviewDTO)).thenReturn(review);
		when(imageFile.getBytes()).thenReturn(new byte[] { 1, 2, 3 });
		when(reviewRepository.save(any(Review.class))).thenReturn(new Review()); // Simulate failure

		ApiResponse<Boolean> response = reviewService.addNewReview(reviewDTO, imageFile);
		assertFalse(response.success());
		assertEquals(ConstantLiterals.REVIEW_ADD_FAIL.getValue(), response.message());
	}
}
