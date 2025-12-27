package com.endava.littlehappiness.service.impl;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.entities.Images;
import com.endava.littlehappiness.entities.Review;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.mapper.OrdersMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ReviewMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.ImageUtil;
import com.endava.littlehappiness.repositories.ReviewRepository;
import com.endava.littlehappiness.service.ReviewService;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * processes all the requests related to the Review entity and provides the
 * requested data as a response
 */

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

	private final ReviewRepository reviewRepository;
	private final ReviewMapper reviewMapper;
	private final ProductAgeColorImageMapper productAgeColorImageMapper;
	private final OrdersMapper ordersMapper;
	private final UserHelperServiceImpl userHelperService;

	/**
	 * Creates new review entry into the database with the help of review data
	 * object and the Multi-part image file as parameter
	 * 
	 * @param reviewDTO     Review data object consists of review data
	 * @param MultipartFile image file
	 * @return ApiResponse<Boolean> - for success ApiResponse containing true value
	 *         - for failure ApiResponse containing error message.
	 */
	@Override
	public ApiResponse<Boolean> addNewReview(ReviewDTO reviewDTO, MultipartFile imageFile) {

		if (Optional.ofNullable(reviewDTO).isEmpty() || Optional.ofNullable(imageFile).isEmpty())
			return ApiResponse.failure(ConstantLiterals.REVIEW_ADD_FAIL.getValue());

		long userId = userHelperService.getUserId();
		if (userId == 0)
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());

		Review review = reviewMapper.toReview(reviewDTO);
		review.setCreatedOn(LocalDateTime.now());
		review.setCreatedBy(userId);

		Images images = new Images();
		images.setName(imageFile.getOriginalFilename());
		images.setType(imageFile.getContentType());
		try {
			images.setImage(ImageUtil.compressImage(imageFile.getBytes()));
		} catch (IOException e) {
			return ApiResponse.failure(ConstantLiterals.REVIEW_ADD_FAIL.getValue());
		}

		review.setImages(images);
		review.getImages().setReview(review);
		review.setProductAgeColorImage(
				productAgeColorImageMapper.toProductAgeColorImage(reviewDTO.getProductAgeColorImage()));
		review.setOrder(ordersMapper.toOrders(reviewDTO.getOrder()));

		Users user = new Users();
		user.setId(userId);
		review.setUser(user);
		Review savedReview = reviewRepository.save(review);
		if (savedReview.getId() != 0)
			return ApiResponse.success(ConstantLiterals.REVIEW_ADDED_SUCCESS.getValue(), true);
		else
			return ApiResponse.failure(ConstantLiterals.REVIEW_ADD_FAIL.getValue());
	}
}
