package com.endava.littlehappiness.service.impl;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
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
import com.endava.littlehappiness.models.ImageUtil;
import com.endava.littlehappiness.repositories.ImagesRepository;
import com.endava.littlehappiness.repositories.ProductAgeColorImageRepository;
import com.endava.littlehappiness.service.ProductAgeColorImageService;

import lombok.AllArgsConstructor;

/**
 * Handles all the requests related to ProductAgeColorImage (Product variant)
 * entity and provides number of methods to perform CRUD and other operations It
 * implements ProductAgeColorImageService interface
 */
@Service
@AllArgsConstructor
public class ProductAgeColorImageServiceImpl implements ProductAgeColorImageService {
	private final ProductAgeColorImageRepository productAgeColorImageRepository;
	private final AgeMapper ageMapper;
	private final ColorsMapper colorsMapper;
	private final ProductMapper productMapper;
	private final ImagesRepository imagesRepository;
	private final ProductAgeColorImageMapper productAgeColorImageMapper;

	/**
	 * Reduces the quantity after the successful payment by the user
	 * 
	 * @param productIDAndQuantityDTOs list of all the data objects containing the
	 *                                 productAgeColorImageId and the changes
	 *                                 quantity
	 * @return ApiResponse<Boolean> - for success ApiResponse containing boolean
	 *         value true - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> reduceQuantityOfProduct(List<ProductIDAndQuantityDTO> productIDAndQuantityDTOs) {
		if (Optional.ofNullable(productIDAndQuantityDTOs).isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_NOT_FOUND.getValue());

		productIDAndQuantityDTOs.forEach(productVariant -> {
			Optional<ProductAgeColorImage> product = productAgeColorImageRepository
					.findById(productVariant.getProductAgeColorImageId());

			product.get().setQuantity(product.get().getQuantity() - productVariant.getChangedQuantity());
			productAgeColorImageRepository.save(product.get());
		});

		return ApiResponse.success(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), true);
	}

	/**
	 * Handles the request to edit or modify the product variant
	 * 
	 * @param ProductAgeColorImageDTO - data object containing the data to be
	 *                                updated
	 * @param MultiartFile            - image file to be updated
	 * @return ApiResponse<Boolean> - for success - ApiResponse containing a true
	 *         value, for failure response containing an error message
	 */
	@Override
	public ApiResponse<Boolean> updateProductAgeColorImage(ProductAgeColorImageDTO dto, MultipartFile image) {
		if (Optional.ofNullable(dto).isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue());

		if (dto.getId() == 0) {
			ProductAgeColorImage productVariant = productAgeColorImageMapper.toProductAgeColorImage(dto);
			productVariant.setAge(ageMapper.toAge(dto.getAge()));
			productVariant.setColors(colorsMapper.toColors(dto.getColors()));
			productVariant.setProduct(productMapper.toProduct(dto.getProduct()));
			productVariant.setIsActiveStatus(IsActiveStatus.ACTIVE);

			Images images = new Images();
			images.setName(image.getOriginalFilename());
			images.setType(image.getContentType());
			try {
				images.setImage(ImageUtil.compressImage(image.getBytes()));
			} catch (IOException e) {
				return ApiResponse.failure(ConstantLiterals.UNABLE_TO_UPLOAD_IMAGE.getValue());
			}
			productVariant.setImage(images);

			ProductAgeColorImage updatedVariant = productAgeColorImageRepository.save(productVariant);
			if (updatedVariant.getId() == 0) {
				return ApiResponse.failure(ConstantLiterals.PRODUCT_VARIANT_ADD_FAILURE.getValue());
			} else {
				return ApiResponse.success(ConstantLiterals.PRODUCT_VARIANT_ADDED_SUCCESS.getValue(), true);
			}
		}

		Optional<ProductAgeColorImage> existingVariantOpt = productAgeColorImageRepository.findById(dto.getId());
		if (existingVariantOpt.isEmpty()) {
			return ApiResponse.failure(ConstantLiterals.PRODUCT_NOT_FOUND.getValue());
		}

		ProductAgeColorImage existingVariant = existingVariantOpt.get();

		existingVariant.setAge(ageMapper.toAge(dto.getAge()));
		existingVariant.setColors(colorsMapper.toColors(dto.getColors()));
		existingVariant.setProduct(productMapper.toProduct(dto.getProduct()));
		existingVariant.setPrice(dto.getPrice());
		existingVariant.setQuantity(dto.getQuantity());
		existingVariant.setIsActiveStatus(IsActiveStatus.ACTIVE);

		long imageIdToBeDeleted = 0;
		if (image != null && !image.isEmpty()) {
			Images images = new Images();
			images.setName(image.getOriginalFilename());
			images.setType(image.getContentType());
			try {
				images.setImage(ImageUtil.compressImage(image.getBytes()));
			} catch (IOException e) {
				return ApiResponse.failure(ConstantLiterals.UNABLE_TO_UPLOAD_IMAGE.getValue());
			}
			imageIdToBeDeleted = existingVariant.getImage().getId();
			existingVariant.setImage(images);
		}

		ProductAgeColorImage updatedVariant = productAgeColorImageRepository.save(existingVariant);
		if (imageIdToBeDeleted != 0)
			imagesRepository.deleteById(imageIdToBeDeleted);

		if (updatedVariant.getId() == 0) {
			return ApiResponse.failure(ConstantLiterals.PRODUCT_UPDATE_FAIL.getValue());
		} else {
			return ApiResponse.success(ConstantLiterals.PRODUCT_UPDATE_SUCCESS.getValue(), true);
		}
	}

	/**
	 * Performs the task to soft delete a product variant
	 * 
	 * @param productAgeColorImageId - id of the product variant
	 * @return ApiResponse<Boolean> ApiResponse<Boolean> - for success - ApiResponse
	 *         containing a true value, for failure response containing an error
	 *         message
	 */
	@Override
	public ApiResponse<Boolean> deleteProductAgeColorImage(long productAgeColorImageId) {
		Optional<ProductAgeColorImage> productVariant = productAgeColorImageRepository.findById(productAgeColorImageId);
		if (productVariant.isEmpty())
			return ApiResponse.failure(ConstantLiterals.PRODUCT_NOT_FOUND.getValue());

		productVariant.get().setIsActiveStatus(IsActiveStatus.INACTIVE);
		productAgeColorImageRepository.save(productVariant.get());
		return ApiResponse.success(ConstantLiterals.PRODUCT_DELETED_SUCCESS.getValue(), true);
	}
}
