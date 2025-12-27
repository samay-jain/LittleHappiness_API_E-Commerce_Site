package com.endava.littlehappiness.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.dtos.ImagesDTO;
import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.entities.Cart;
import com.endava.littlehappiness.entities.CartItems;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.mapper.CartItemsMapper;
import com.endava.littlehappiness.mapper.CartMapper;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.mapper.ImagesMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.ImageUtil;
import com.endava.littlehappiness.repositories.CartItemsRepository;
import com.endava.littlehappiness.service.CartItemsService;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

/**
 * Handles requests related to CartItems and also provides methods for CRUD
 * operation It implements CartItemsService interface
 */
@Service
@AllArgsConstructor
public class CartItemsServiceImpl implements CartItemsService {

	private final CartItemsRepository cartItemsRepository;
	private final CartItemsMapper cartItemsMapper;
	private final CartMapper cartMapper;
	private final ProductAgeColorImageMapper productAgeColorImageMapper;
	private final AgeMapper ageMapper;
	private final ColorsMapper colorsMapper;
	private final ProductMapper productMapper;
	private final ImagesMapper imagesMapper;

	private final UserHelperServiceImpl userHelperService;

	/**
	 * Fetches all the cart items of the User
	 * 
	 * @return ApiResponse<List<CartItemsDTO>> - for success ApiResponse containing
	 *         list of all cartItems. - for failure ApiResponse containing an error
	 *         message.
	 */
	@Override
	public ApiResponse<List<CartItemsDTO>> getCartItemsOfUser() {
		List<CartItems> cartItems = userHelperService.getCartItems();
		if (Optional.ofNullable(cartItems).isEmpty())
			return ApiResponse.failure(ConstantLiterals.CARTID_FETCH_FAIL.getValue());

		List<CartItemsDTO> cartItemsDTOs = cartItems.stream().map(cartItem -> {
			CartItemsDTO cartItemDTO = cartItemsMapper.toCartItemsDTO(cartItem);

			ProductAgeColorImageDTO productAgeColorImageDTO = productAgeColorImageMapper
					.toProductAgeColorImageDTO(cartItem.getProductAgeColorImage());
			productAgeColorImageDTO.setAge(ageMapper.toAgeDTO(cartItem.getProductAgeColorImage().getAge()));
			productAgeColorImageDTO.setColors(colorsMapper.toColorsDTO(cartItem.getProductAgeColorImage().getColors()));
			productAgeColorImageDTO
					.setProduct(productMapper.toProductDTO(cartItem.getProductAgeColorImage().getProduct()));

			ImagesDTO productImagesDTO = imagesMapper.toImagesDTO(cartItem.getProductAgeColorImage().getImage());
			try {
				productImagesDTO.setImage(ImageUtil.decompressImage(productImagesDTO.getImage()));
			} catch (Exception e) {
				e.getMessage();
			}
			productAgeColorImageDTO.setImage(productImagesDTO);

			cartItemDTO.setProductAgeColorImage(productAgeColorImageDTO);
			cartItemDTO.setCart(cartMapper.toCartDTO(cartItem.getCart()));
			return cartItemDTO;
		}).toList();
		return ApiResponse.success(ConstantLiterals.CARTITEMS_FETCHED_SUCCESS.getValue(), cartItemsDTOs);
	}

	/**
	 * Adds items into the cart using the using CartItems data object
	 * 
	 * @param cartItemsDTO cartItems data object
	 * @return ApiResponse<Boolean> - for success ApiResponse containing the true
	 *         value - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> addCartItem(CartItemsDTO cartItemsDTO) {
		if (Optional.ofNullable(cartItemsDTO).isEmpty())
			return ApiResponse.failure(ConstantLiterals.CARTITEM_ADD_FAIL.getValue());

		long cartId = userHelperService.getUserCartId();

		CartItems cartItems = cartItemsMapper.toCartItems(cartItemsDTO);

		Cart cart = new Cart();
		cart.setId(cartId);
		cartItems.setCart(cart);

		cartItems.setProductAgeColorImage(
				productAgeColorImageMapper.toProductAgeColorImage(cartItemsDTO.getProductAgeColorImage()));

		cartItems.setCreatedOn(LocalDateTime.now());

		CartItems savedCartItem = cartItemsRepository.save(cartItems);

		if (savedCartItem.getId() != 0)
			return ApiResponse.success(ConstantLiterals.CARTITEM_ADDED_SUCCESS.getValue(), true);
		else
			return ApiResponse.failure(ConstantLiterals.CARTITEM_ADD_FAIL.getValue());
	}

	/**
	 * updates items into the cart using the using CartItems data object
	 * 
	 * @param cartItemsDTO cartItems data object
	 * @return ApiResponse<Boolean> - for success ApiResponse containing the true
	 *         value - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> updateCartItemById(CartItemsDTO cartItemsDTO) {
		if (Optional.ofNullable(cartItemsDTO).isEmpty())
			return ApiResponse.failure(ConstantLiterals.CARTITEM_UPDATE_FAIL.getValue());

		long cartId = userHelperService.getUserCartId();

		CartItems cartItems = cartItemsMapper.toCartItems(cartItemsDTO);

		Cart cart = new Cart();
		cart.setId(cartId);
		cartItems.setCart(cart);

		cartItems.setProductAgeColorImage(
				productAgeColorImageMapper.toProductAgeColorImage(cartItemsDTO.getProductAgeColorImage()));

		Optional<CartItems> fetchedCartItem = cartItemsRepository.findById(cartItemsDTO.getId());
		if (fetchedCartItem.isEmpty())
			return ApiResponse.failure(ConstantLiterals.CARTITEM_UPDATE_FAIL.getValue());

		cartItems.setCreatedOn(fetchedCartItem.get().getCreatedOn());
		cartItems.setUpdatedOn(LocalDateTime.now());

		cartItemsRepository.save(cartItems);
		if (cartItems.getId() != 0)
			return ApiResponse.success(ConstantLiterals.CARTITEM_UPDATED_SUCCESS.getValue(), true);
		else
			return ApiResponse.failure(ConstantLiterals.CARTITEM_UPDATE_FAIL.getValue());
	}

	/**
	 * deletes all the CartItems of the user
	 * 
	 * @return ApiResponse<Boolean> - for success ApiResponse containing the boolean
	 *         value - for failure ApiResponse containing an error message
	 */
	@Transactional
	@Override
	public ApiResponse<Boolean> deleteCartItemsByCartId() {
		long cartId = userHelperService.getUserCartId();

		cartItemsRepository.deleteAllByCartId(cartId);
		if (cartItemsRepository.findByCartId(cartId).isEmpty())
			return ApiResponse.success(ConstantLiterals.CARTITEMS_DELETED_SUCCESS.getValue(), true);
		else
			return ApiResponse.failure(ConstantLiterals.CARTITEM_DELETE_FAIL.getValue());
	}

	/**
	 * deletes a particular cartItem using cartitemId
	 * 
	 * @param cartItemId cartItemId is being used for performing delete operation
	 * @return ApiResponse<Boolean> - for success ApiResponse containing the boolean
	 *         value - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> deleteCartItemById(long cartItemId) {
		cartItemsRepository.deleteById(cartItemId);
		if (cartItemsRepository.findById(cartItemId).isEmpty())
			return ApiResponse.success(ConstantLiterals.CARTITEM_DELETED_SUCCESS.getValue(), true);
		else
			return ApiResponse.failure(ConstantLiterals.CARTITEM_DELETE_FAIL.getValue());
	}

	/**
	 * Checks if the cartItem is already present in the repository or not and
	 * returns boolean value
	 * 
	 * @param cartItemId cartItemId of the Item
	 * @return ApiResponse<Boolean> - for success ApiResponse containing Boolean
	 *         value - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> isItemAlreadyInCart(long productAgeColorImageId) {
		List<CartItems> cartItems = userHelperService.getCartItems();
		boolean isPresent = !cartItems.stream()
				.filter(item -> item.getProductAgeColorImage().getId() == productAgeColorImageId).toList().isEmpty();

		return ApiResponse.success(ConstantLiterals.CART_FETCHED_SUCCESS.getValue(), isPresent);
	}

	/**
	 * Calculates total of CartItem quantity and returns it
	 * 
	 * @return ApiResponse<Boolean> - ApiResponse containing Total count
	 * 
	 */
	@Override
	public ApiResponse<Long> getCartItemsCount() {
		List<CartItems> cartItems = userHelperService.getCartItems();

		return ApiResponse.success(ConstantLiterals.CARTITEM_COUNT_FETCH_SUCCESS.getValue(),
				cartItems.stream().mapToLong(CartItems::getOrderQuantity).sum());
	}

}
