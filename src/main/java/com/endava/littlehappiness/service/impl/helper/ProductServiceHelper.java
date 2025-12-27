package com.endava.littlehappiness.service.impl.helper;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.ImagesDTO;
import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.dtos.ReviewDTO;
import com.endava.littlehappiness.entities.Product;
import com.endava.littlehappiness.enums.IsActiveStatus;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.mapper.CategoryMapper;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.mapper.ImagesMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.mapper.ReviewMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.ImageUtil;

import lombok.RequiredArgsConstructor;

@Service
@Component
@RequiredArgsConstructor
public class ProductServiceHelper {

	private final ProductMapper productMapper;
	private final CategoryMapper categoryMapper;
	private final ProductAgeColorImageMapper productAgeColorImageMapper;
	private final AgeMapper ageMapper;
	private final ColorsMapper colorsMapper;
	private final ReviewMapper reviewMapper;
	private final ImagesMapper imagesMapper;
	private final UsersMapper userMapper;
//	private final ApplicationContext applicationContext;
//
//	public void createProxyAndUpdateCache(List<ProductDTO> productsList) {
//		ProductServiceHelper self = applicationContext.getBean(ProductServiceHelper.class);
//		self.updateProductsCache(productsList);
//	}
//
//	@Transactional
//	@CachePut(value = AnnotationConstants.PRODUCT_CACHE_VALUE, key = AnnotationConstants.PRODUCT_CACHE_KEY)
//	public ApiResponse<List<ProductDTO>> updateProductsCache(List<ProductDTO> updatedList) {
//		return ApiResponse.success(ConstantLiterals.PRODUCTS_FETCHED_SUCCESS.getValue(), updatedList);
//	}
//
//	public void removeProductFromCache(long productId, List<ProductDTO> allProductList) {
//		List<ProductDTO> updatedList = allProductList.stream().filter(product -> product.getId() != productId).toList();
//
//		createProxyAndUpdateCache(updatedList);
//	}
//
//	public void addProductInCache(Optional<Product> product, List<ProductDTO> allProductList) {
//		if (product.isEmpty())
//			return;
//
//		ProductDTO dto = convertProductToProductDTO(product.get());
//		List<ProductDTO> productsList = new ArrayList<>(allProductList);
//		productsList.add(dto);
//
//		createProxyAndUpdateCache(productsList);
//	}
//
//	public void updateProductInCache(Optional<Product> product, List<ProductDTO> allProductList) {
//		if (product.isEmpty())
//			return;
//
//		ProductDTO dto = convertProductToProductDTO(product.get());
//		List<ProductDTO> updatedList = allProductList.stream().filter(prod -> prod.getId() != dto.getId())
//				.collect(Collectors.toList());
//
//		updatedList.add(dto);
//		createProxyAndUpdateCache(updatedList);
//	}

	public ProductDTO convertProductToProductDTO(Product product) {
		ProductDTO dto = productMapper.toProductDTO(product);
		dto.setCategories(product.getCategories().stream().map(categoryMapper::toCategoryDTO).toList());
		dto.setProductAgeColorImages(product.getProductAgeColorImages().stream()
				.filter(productAgeColorImage -> productAgeColorImage.getIsActiveStatus() == IsActiveStatus.ACTIVE)
				.map(productAgeColorImage -> {
					ProductAgeColorImageDTO productAgeColorImageDTO = productAgeColorImageMapper
							.toProductAgeColorImageDTO(productAgeColorImage);
					productAgeColorImageDTO.setAge(ageMapper.toAgeDTO(productAgeColorImage.getAge()));
					productAgeColorImageDTO.setColors(colorsMapper.toColorsDTO(productAgeColorImage.getColors()));

					ImagesDTO imagesDTO = imagesMapper.toImagesDTO(productAgeColorImage.getImage());
					try {
						imagesDTO.setImage(ImageUtil.decompressImage(imagesDTO.getImage()));
					} catch (Exception e) {
						ApiResponse.failure(ConstantLiterals.PRODUCT_FETCH_FAIL.getValue());
					}

					productAgeColorImageDTO.setImage(imagesDTO);

					productAgeColorImageDTO.setReviews(productAgeColorImage.getReviews().stream().map(review -> {
						ReviewDTO reviewDTO = reviewMapper.toReviewDTO(review);

						ImagesDTO reviewImagesDTO = imagesMapper.toImagesDTO(review.getImages());
						try {
							reviewImagesDTO.setImage(ImageUtil.decompressImage(reviewImagesDTO.getImage()));
						} catch (Exception e) {
							ApiResponse.failure(ConstantLiterals.PRODUCT_FETCH_FAIL.getValue());
						}

						reviewDTO.setImages(reviewImagesDTO);
						reviewDTO.setUser(userMapper.toUsersDTO(review.getUser()));
						return reviewDTO;
					}).toList());

					return productAgeColorImageDTO;
				}).toList());
		return dto;
	}
}
