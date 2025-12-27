package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.entities.Review;

@Component
public class ReviewMapper {
	public ReviewDTO toReviewDTO(Review review) {
		ReviewDTO dto = new ReviewDTO();
		dto.setId(review.getId());
		dto.setComment(review.getComment());
		dto.setRating(review.getRating());
		dto.setCreatedOn(review.getCreatedOn());
		return dto;
	}

	public Review toReview(ReviewDTO dto) {
		Review review = new Review();
		review.setComment(dto.getComment());
		review.setId(dto.getId());
		review.setRating(dto.getRating());
		review.setCreatedOn(dto.getCreatedOn());
		return review;
	}
}
