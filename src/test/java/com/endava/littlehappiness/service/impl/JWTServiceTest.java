package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.security.NoSuchAlgorithmException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

@ExtendWith(MockitoExtension.class)
class JWTServiceTest {

	@InjectMocks
	private JWTService jwtService;

	@Mock
	private UserDetails userDetails;

	private String token;

	@BeforeEach
	void setUp() throws NoSuchAlgorithmException {
		jwtService = new JWTService();
		token = jwtService.generateToken("test@example.com");
	}

	@Test
	void testGenerateToken() {
		assertNotNull(token);
		assertFalse(token.isEmpty());
	}

	@Test
	void testExtractEmailOrMobileNo() {
		String extractedSubject = jwtService.extractEmailOrMobileNo(token);
		assertEquals("test@example.com", extractedSubject);
	}

	@Test
	void testValidateTokenValid() {
		when(userDetails.getUsername()).thenReturn("test@example.com");
		assertTrue(jwtService.validateToken(token, userDetails));
	}

	@Test
	void testValidateTokenInvalid() {
		when(userDetails.getUsername()).thenReturn("wrong@example.com");
		assertFalse(jwtService.validateToken(token, userDetails));
	}

	@Test
	void testIsTokenExpiredFalse() {
		assertFalse(jwtService.validateToken(token, userDetails));
	}
}
