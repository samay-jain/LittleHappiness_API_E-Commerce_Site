package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.endava.littlehappiness.dtos.CartItemsDTO;
import com.endava.littlehappiness.dtos.ImagesDTO;
import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.entities.Cart;
import com.endava.littlehappiness.entities.CartItems;
import com.endava.littlehappiness.entities.Images;
import com.endava.littlehappiness.entities.ProductAgeColorImage;
import com.endava.littlehappiness.entities.Users;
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
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

@ExtendWith(MockitoExtension.class)
class CartItemsServiceImplTest {

	@Mock
	private CartItemsMapper cartItemsMapper;
	@Mock
	private CartItemsRepository cartItemsRepository;
	@Mock
	private CartMapper cartMapper;
	@Mock
	private ProductAgeColorImageMapper productAgeColorImageMapper;
	@Mock
	private AgeMapper ageMapper;
	@Mock
	private ColorsMapper colorsMapper;
	@Mock
	private ProductMapper productMapper;
	@Mock
	private ImagesMapper imagesMapper;
	@Mock
	private ImageUtil imageUtil;
	@Mock
	private UserHelperServiceImpl userHelperService;
	@Mock
	private List<CartItems> cartItems;
	

	@InjectMocks
	private CartItemsServiceImpl cartItemsService;

	private Users user;
	private Cart cart;
	private CartItems cartItem;
	private CartItemsDTO cartItemDTO;

	@BeforeEach
	void setUp() {
		ProductAgeColorImage productAgeColorImage = new ProductAgeColorImage();

		cartItem = new CartItems();
		cartItem.setProductAgeColorImage(productAgeColorImage);

		cart = new Cart();
		cart.setCartItems(List.of(cartItem));

		user = new Users();
		user.setCart(cart);

		cartItemDTO = new CartItemsDTO();
		cartItemDTO.setId(1);
	}

	@Test
	void testGetCartItemsOfUserSuccess() {
	    ProductAgeColorImage productAgeColorImage = mock(ProductAgeColorImage.class);
	    when(productAgeColorImage.getImage()).thenReturn(mock(Images.class));

	    cartItem = new CartItems();
	    cartItem.setProductAgeColorImage(productAgeColorImage);

	    cartItemDTO = new CartItemsDTO();
	    cartItemDTO.setId(1);

	    when(userHelperService.getCartItems()).thenReturn(Arrays.asList(cartItem));
	    when(cartItemsMapper.toCartItemsDTO(cartItem)).thenReturn(cartItemDTO);
	    when(productAgeColorImageMapper.toProductAgeColorImageDTO(productAgeColorImage))
	        .thenReturn(new ProductAgeColorImageDTO());
	    when(imagesMapper.toImagesDTO(any())).thenReturn(new ImagesDTO());

	    ApiResponse<List<CartItemsDTO>> response = cartItemsService.getCartItemsOfUser();

	    assertNotNull(response);
	    assertTrue(response.success());
	    assertEquals(ConstantLiterals.CARTITEMS_FETCHED_SUCCESS.getValue(), response.message());
	    assertEquals(1, response.data().size());
	}



	@Test
	void testGetCartItemsOfUserFailureCartItemsNull() {
		user.getCart().setCartItems(null);

		when(userHelperService.getCartItems()).thenReturn(null);

		ApiResponse<List<CartItemsDTO>> response = cartItemsService.getCartItemsOfUser();

		assertNotNull(response);
		assertFalse(response.success());
		assertEquals(ConstantLiterals.CARTID_FETCH_FAIL.getValue(), response.message());
		assertNull(response.data());

		verifyNoInteractions(cartItemsMapper, productAgeColorImageMapper, imagesMapper);
	}

	@Test
	void testGetCartItemsOfUserFailureEmptyCart() {
		user.getCart().setCartItems(Collections.emptyList());

		ApiResponse<List<CartItemsDTO>> response = cartItemsService.getCartItemsOfUser();

		assertNotNull(response);
		assertTrue(response.success());
		assertEquals(ConstantLiterals.CARTITEMS_FETCHED_SUCCESS.getValue(), response.message());
		assertEquals(0, response.data().size());

		verifyNoInteractions(cartItemsMapper, productAgeColorImageMapper, imagesMapper);
	}

	@Test
	void testAddCartItemSuccess() {
		when(userHelperService.getUserCartId()).thenReturn(1L);


		CartItemsDTO cartItemsDTO = new CartItemsDTO();
		CartItems cartItems1 = new CartItems();
		cartItems1.setId(1L);
		CartItems savedCartItems = new CartItems();
		savedCartItems.setId(1L);

		when(cartItemsMapper.toCartItems(cartItemsDTO)).thenReturn(cartItems1);
		when(cartItemsRepository.save(cartItems1)).thenReturn(savedCartItems);

		ApiResponse<Boolean> response = cartItemsService.addCartItem(cartItemsDTO);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.CARTITEM_ADDED_SUCCESS.getValue(), response.message());
		assertTrue(response.data());

		verify(cartItemsRepository, times(1)).save(cartItems1);
	}

	@Test
	void testAddCartItemNullCartItemsDTO() {
		ApiResponse<Boolean> response = cartItemsService.addCartItem(null);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.CARTITEM_ADD_FAIL.getValue(), response.message());
		assertNull(response.data());

		verify(cartItemsRepository, never()).save(any());
	}


	@Test
	void testAddCartItemFailedSave() {

		CartItemsDTO cartItemsDTO = new CartItemsDTO();
		CartItems cartItems1 = new CartItems();
		cartItems1.setId(0L);

		when(userHelperService.getUserCartId()).thenReturn(1L);
		when(cartItemsMapper.toCartItems(cartItemsDTO)).thenReturn(cartItems1);
		when(cartItemsRepository.save(cartItems1)).thenReturn(cartItems1);

		ApiResponse<Boolean> response = cartItemsService.addCartItem(cartItemsDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.CARTITEM_ADD_FAIL.getValue(), response.message());
		assertNull(response.data());

		verify(cartItemsRepository, times(1)).save(cartItems1);
	}

	@Test
	void testUpdateCartItemByIdSuccess() {
		CartItemsDTO cartItemsDTO = new CartItemsDTO();
		cartItemsDTO.setId(1L);

		CartItems cartItems1 = new CartItems();
		cartItems1.setId(1L);
		cartItems1.setCreatedOn(LocalDateTime.now());

		CartItems existingCartItem = new CartItems();
		existingCartItem.setId(1L);
		existingCartItem.setCreatedOn(LocalDateTime.now());
		
		when(userHelperService.getUserCartId()).thenReturn(1L);
		when(cartItemsMapper.toCartItems(cartItemsDTO)).thenReturn(cartItems1);
		when(cartItemsRepository.findById(1L)).thenReturn(Optional.of(existingCartItem));
		when(cartItemsRepository.save(cartItems1)).thenReturn(cartItems1);

		ApiResponse<Boolean> response = cartItemsService.updateCartItemById(cartItemsDTO);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.CARTITEM_UPDATED_SUCCESS.getValue(), response.message());
		assertTrue(response.data());

		verify(cartItemsRepository, times(1)).save(cartItems1);
	}

	@Test
	void testUpdateCartItemByIdFailureItemNotFound() {
		CartItemsDTO cartItemsDTO = new CartItemsDTO();
		cartItemsDTO.setId(2L);

		when(userHelperService.getUserCartId()).thenReturn(1L);
		when(cartItemsRepository.findById(2L)).thenReturn(Optional.empty());
		when(cartItemsMapper.toCartItems(cartItemsDTO)).thenReturn(cartItem);

		ApiResponse<Boolean> response = cartItemsService.updateCartItemById(cartItemsDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.CARTITEM_UPDATE_FAIL.getValue(), response.message());
		assertNull(response.data());

		verify(cartItemsRepository, never()).save(any());
	}

	@Test
	void testDeleteCartItemsByCartIdSuccess() {

		long cartId = 123L;
		when(userHelperService.getUserCartId()).thenReturn(cartId);
		when(cartItemsRepository.findByCartId(cartId)).thenReturn(Collections.emptyList());

		ApiResponse<Boolean> response = cartItemsService.deleteCartItemsByCartId();

		assertTrue(response.success());
		assertEquals(ConstantLiterals.CARTITEMS_DELETED_SUCCESS.getValue(), response.message());
		assertTrue(response.data());

		verify(cartItemsRepository, times(1)).deleteAllByCartId(cartId);
		verify(cartItemsRepository, times(1)).findByCartId(cartId);
	}

	@Test
	void testDeleteCartItemsByCartIdFailureItemsNotDeleted() {
		long cartId = 123L;
		when(userHelperService.getUserCartId()).thenReturn(cartId);
		when(cartItemsRepository.findByCartId(cartId)).thenReturn(List.of(new CartItems())); // Not empty

		ApiResponse<Boolean> response = cartItemsService.deleteCartItemsByCartId();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.CARTITEM_DELETE_FAIL.getValue(), response.message());
		assertNull(response.data());

		verify(cartItemsRepository, times(1)).deleteAllByCartId(cartId);
		verify(cartItemsRepository, times(1)).findByCartId(cartId);
	}

	@Test
	void testDeleteCartItemByIdSuccess() {
		long cartItemId = 1L;
		when(cartItemsRepository.findById(cartItemId)).thenReturn(Optional.empty());

		ApiResponse<Boolean> response = cartItemsService.deleteCartItemById(cartItemId);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.CARTITEM_DELETED_SUCCESS.getValue(), response.message());
		assertTrue(response.data());

		verify(cartItemsRepository, times(1)).deleteById(cartItemId);
		verify(cartItemsRepository, times(1)).findById(cartItemId);
	}

	@Test
	void testDeleteCartItemByIdFailureItemNotDeleted() {
		long cartItemId = 1L;
		when(cartItemsRepository.findById(cartItemId)).thenReturn(Optional.of(new CartItems())); // Not empty

		ApiResponse<Boolean> response = cartItemsService.deleteCartItemById(cartItemId);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.CARTITEM_DELETE_FAIL.getValue(), response.message());
		assertNull(response.data());

		verify(cartItemsRepository, times(1)).deleteById(cartItemId);
		verify(cartItemsRepository, times(1)).findById(cartItemId);
	}

	@Test
	void testIsItemAlreadyInCartSuccess() {
		long productAgeColorImageId = 123L;

		ApiResponse<Boolean> response = cartItemsService.isItemAlreadyInCart(productAgeColorImageId);
		assertTrue(response.success());
		assertFalse(response.data());
		assertEquals(ConstantLiterals.CART_FETCHED_SUCCESS.getValue(), response.message());
	}

	@Test
	void testGetCartItemsCount() {
		CartItems cartItem1 = new CartItems();
		cartItem1.setOrderQuantity(2);
		CartItems cartItem2 = new CartItems();
		cartItem2.setOrderQuantity(3);

		when(userHelperService.getCartItems()).thenReturn(Arrays.asList(cartItem1, cartItem2));

		ApiResponse<Long> response = cartItemsService.getCartItemsCount();
		assertNotNull(response);
		assertEquals(ConstantLiterals.CARTITEM_COUNT_FETCH_SUCCESS.getValue(), response.message());
		assertEquals(5L, response.data());
	}
}
