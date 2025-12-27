package com.endava.littlehappiness.service;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.models.ApiResponse;

@Component
public interface ReviewService {
	public ApiResponse<Boolean> addNewReview(ReviewDTO reviewDTO, MultipartFile imageFile);
}
