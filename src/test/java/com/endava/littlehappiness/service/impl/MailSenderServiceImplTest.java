package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.util.ReflectionTestUtils;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.dtos.OrderProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.dtos.ProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import jakarta.mail.internet.MimeMessage;

@ExtendWith(MockitoExtension.class)
class MailSenderServiceImplTest {

	@Mock
	private JavaMailSender javaMailSender;

	@InjectMocks
	private MailSenderServiceImpl mailSenderService;
	
	@Mock
	private UserHelperServiceImpl userHelperService;

	private Users user;

	@BeforeEach
	void setUp() {
		user = new Users();
		user.setEmail("test@example.com");
		user.setName("Test User");
		ReflectionTestUtils.setField(mailSenderService, "fromEmail", "mr.samayjain@gmail.com");
		ReflectionTestUtils.setField(mailSenderService, "emailLogoPath", "logoPath");
	}

	@Test
	void testSendEmailWithHtmlBodyForOrderConfirmationFailureUserNotFound() {
		when(userHelperService.getUser()).thenReturn(null);

		OrdersDTO order = mock(OrdersDTO.class);

		ApiResponse<String> response = mailSenderService.sendEmailWithHtmlBodyForOrderConfirmation(order);

		assertNull(response.data());
		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testSendEmailWithHtmlBodyForOrderConfirmationSuccess() {
		when(userHelperService.getUser()).thenReturn(user);

		OrdersDTO order = mock(OrdersDTO.class);
		OrderProductAgeColorImageDTO orderProductAgeColorImageDTO = mock(OrderProductAgeColorImageDTO.class);
		ProductAgeColorImageDTO productAgeColorImageDTO = mock(ProductAgeColorImageDTO.class);

		when(order.getDateAndTime()).thenReturn(LocalDateTime.now());
		when(order.getId()).thenReturn(123L);
		when(order.getTotalAmount()).thenReturn(500.0);
		when(order.getOrderProducts()).thenReturn(Arrays.asList(orderProductAgeColorImageDTO));

		when(orderProductAgeColorImageDTO.getProductAgeColorImage()).thenReturn(productAgeColorImageDTO);
		when(productAgeColorImageDTO.getPrice()).thenReturn(200.0);
		when(productAgeColorImageDTO.getProduct()).thenReturn(new ProductDTO());
		when(productAgeColorImageDTO.getAge()).thenReturn(new AgeDTO());
		when(productAgeColorImageDTO.getColors()).thenReturn(new ColorsDTO());

		MimeMessage mimeMessage = mock(MimeMessage.class);
		when(javaMailSender.createMimeMessage()).thenReturn(mimeMessage);

		ApiResponse<String> response = mailSenderService.sendEmailWithHtmlBodyForOrderConfirmation(order);
		assertNotNull(response);
		assertTrue(response.success());
		assertEquals(ConstantLiterals.EMAIL_SENT_SUCCESS.getValue(), response.message());
	}

	@Test
	void testSendEmailWithHtmlBodyForOrderConfirmationFailureNullOrder() {
		ApiResponse<String> response = mailSenderService.sendEmailWithHtmlBodyForOrderConfirmation(null);

		assertNotNull(response);
		assertFalse(response.success());
		assertEquals(ConstantLiterals.EMAIL_SENDING_FAIL.getValue(), response.message());
	}

	@Test
	void testSendEmailWithHtmlBodyForOrderConfirmationFailureException() {
		when(userHelperService.getUser()).thenReturn(user);
		OrdersDTO order = new OrdersDTO();
		ApiResponse<String> response = mailSenderService.sendEmailWithHtmlBodyForOrderConfirmation(order);		
		assertNotNull(response);
		assertFalse(response.success());
		assertTrue(response.message().contains(ConstantLiterals.EMAIL_SENDING_FAIL.getValue()));
	}
}