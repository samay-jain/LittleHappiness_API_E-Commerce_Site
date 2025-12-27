package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.entities.Review;

class ReviewMapperTest {

	private ReviewMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new ReviewMapper();
	}

	@Test
	void testToReviewDTO() {
		Review review = new Review();
		review.setId(1L);
		review.setComment("Great product!");
		review.setRating(5);
		review.setCreatedOn(LocalDateTime.now());

		ReviewDTO dto = mapper.toReviewDTO(review);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("Great product!", dto.getComment());
		assertEquals(5, dto.getRating());
		assertNotNull(dto.getCreatedOn());
	}

	@Test
	void testToReview() {
		ReviewDTO dto = new ReviewDTO();
		dto.setId(2L);
		dto.setComment("Good quality");
		dto.setRating(4);
		dto.setCreatedOn(LocalDateTime.now());

		Review review = mapper.toReview(dto);

		assertNotNull(review);
		assertEquals(2L, review.getId());
		assertEquals("Good quality", review.getComment());
		assertEquals(4, review.getRating());
		assertNotNull(review.getCreatedOn());
	}
}
