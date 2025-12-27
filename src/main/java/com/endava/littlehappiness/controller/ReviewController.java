package com.endava.littlehappiness.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ReviewServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * Handles all the API Calls related to the Review entity and provides various
 * methods to interact with the Review Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_REVIEW)
@RequiredArgsConstructor
public class ReviewController {

	private final ReviewServiceImpl reviewService;

	/**
	 * Handles the request to add new review into the system
	 * 
	 * @param reviewDTO review data object containing the review data
	 * @param imageFile image along with the review
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PostMapping(path = Routes.ADD_REVIEW, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE,
			MediaType.APPLICATION_OCTET_STREAM_VALUE }, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiResponse<Boolean>> addNewReview(@RequestPart ReviewDTO reviewDTO,
			@RequestPart MultipartFile imageFile) {
		return new ResponseEntity<>(reviewService.addNewReview(reviewDTO, imageFile), HttpStatus.OK);
	}
}
