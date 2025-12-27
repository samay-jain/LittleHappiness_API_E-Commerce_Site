package com.endava.littlehappiness.service.impl.helper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import com.endava.littlehappiness.entities.Address;
import com.endava.littlehappiness.entities.Cart;
import com.endava.littlehappiness.entities.CartItems;
import com.endava.littlehappiness.entities.Orders;
import com.endava.littlehappiness.entities.Retailer;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.models.UsersPrincipal;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

@ExtendWith(MockitoExtension.class)
class UserHelperServiceImplTest {

	@Mock
	private SecurityContext securityContext;

	@Mock
	private Authentication authentication;

	@InjectMocks
	private UserHelperServiceImpl userHelperService;

	@Mock
	private UsersPrincipal usersPrincipal;

	@Mock
	private Users user;

	@Mock
	private Retailer retailer;

	@Mock
	private Cart cart;

	@Mock
	private List<CartItems> cartItems;

	@Mock
	private List<Orders> orders;

	@Mock
	private List<Address> addresses;

	@BeforeEach
	public void setUp() {
		SecurityContextHolder.setContext(securityContext);
		when(securityContext.getAuthentication()).thenReturn(authentication);
		when(authentication.getPrincipal()).thenReturn(usersPrincipal);
		when(usersPrincipal.getUser()).thenReturn(user);
	}

	@Test
	void testGetUser() {
		assertEquals(user, userHelperService.getUser());
	}

	@Test
	void testGetUserId() {
		when(user.getId()).thenReturn(1L);
		assertEquals(1L, userHelperService.getUserId());
	}

	@Test
	void testGetRetailerId() {
		when(user.getRetailer()).thenReturn(retailer);
		when(retailer.getId()).thenReturn(1L);
		assertEquals(1L, userHelperService.getRetailerId());
	}

	@Test
	void testGetUserCartId() {
		when(user.getCart()).thenReturn(cart);
		when(cart.getId()).thenReturn(1L);
		assertEquals(1L, userHelperService.getUserCartId());
	}

	@Test
	void testGetUserRole() {
		when(user.getRole()).thenReturn("ROLE_USER");
		assertEquals("ROLE_USER", userHelperService.getUserRole());
	}

	@Test
	void testGetCartItems() {
		when(user.getCart()).thenReturn(cart);
		when(cart.getCartItems()).thenReturn(cartItems);
		assertEquals(cartItems, userHelperService.getCartItems());
	}

	@Test
	void testGetOrdersList() {
		when(user.getOrders()).thenReturn(orders);
		assertEquals(orders, userHelperService.getOrdersList());
	}

	@Test
	void testGetAllAddressOfUser() {
		when(user.getAddresses()).thenReturn(addresses);
		assertEquals(addresses, userHelperService.getAllAddressOfUser());
	}
}
