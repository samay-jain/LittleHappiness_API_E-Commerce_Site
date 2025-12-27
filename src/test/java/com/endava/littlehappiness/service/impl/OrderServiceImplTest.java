package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.endava.littlehappiness.dtos.InvoiceDTO;
import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.entities.Address;
import com.endava.littlehappiness.entities.Invoice;
import com.endava.littlehappiness.entities.Orders;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.mapper.AddressMapper;
import com.endava.littlehappiness.mapper.InvoiceMapper;
import com.endava.littlehappiness.mapper.OrdersMapper;
import com.endava.littlehappiness.mapper.TransactionsMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.OrdersRepository;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

	@InjectMocks
	private OrderServiceImpl orderService;

	@Mock
	private OrdersMapper ordersMapper;
	@Mock
	private OrdersRepository ordersRepository;
	@Mock
	private UserHelperServiceImpl userHelperService;
	@Mock
	private AddressMapper addressMapper;
	@Mock
	private TransactionsMapper transactionsMapper;
	@Mock
	private InvoiceMapper invoiceMapper;
	@Mock
	private Users mockUser;
	@Mock
	private UsersDTO mockUserDTO;
	@Mock
	private UsersMapper usersMapper;

	@BeforeEach
	void setUp() {
		mockUser = new Users();
		mockUser.setId(1L);
	}

	@Test
	void testGetAllOrdersOfUserUserNotFound() {
		mockUser = mock();
		when(userHelperService.getUserId()).thenReturn(0L);

		ApiResponse<List<OrdersDTO>> response = orderService.getAllOrdersOfUser();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
		assertNull(response.data());
	}

	@Test
	void testGetAllOrdersOfUserOrdersFetchFail() {
		mockUser = mock();
		when(userHelperService.getUserId()).thenReturn(1L);

		ApiResponse<List<OrdersDTO>> response = orderService.getAllOrdersOfUser();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ORDER_FETCH_FAIL.getValue(), response.message());
		assertNull(response.data());
	}

	@Test
	void testCreateOrderSuccess() {
		when(userHelperService.getUserId()).thenReturn(1L);

		OrdersDTO ordersDTO = new OrdersDTO();
		Orders mockOrder = new Orders();

		InvoiceDTO invoiceDTO = new InvoiceDTO();
		ordersDTO.setInvoice(invoiceDTO);

		Invoice mockInvoice = new Invoice();
		when(invoiceMapper.toInvoice(any())).thenReturn(mockInvoice);

		when(ordersMapper.toOrders(ordersDTO)).thenReturn(mockOrder);
		when(ordersRepository.save(mockOrder)).thenReturn(mockOrder);
		when(ordersMapper.toOrdersDTO(mockOrder)).thenReturn(ordersDTO);
		when(addressMapper.toAddress(any())).thenReturn(new Address());

		ApiResponse<OrdersDTO> response = orderService.createOrder(ordersDTO);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.ORDER_PLACED_SUCCESS.getValue(), response.message());
	}

	@Test
	void testCreateOrderFailureNullInput() {
		ApiResponse<OrdersDTO> response = orderService.createOrder(null);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ORDER_PLACE_FAIL.getValue(), response.message());
	}
}