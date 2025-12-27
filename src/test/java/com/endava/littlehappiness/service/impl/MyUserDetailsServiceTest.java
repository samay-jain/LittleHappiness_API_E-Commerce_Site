package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.models.UsersPrincipal;
import com.endava.littlehappiness.repositories.UsersRepository;

@ExtendWith(MockitoExtension.class)
class MyUserDetailsServiceTest {

	@Mock
	private UsersRepository usersRepository;

	@InjectMocks
	private MyUserDetailsService myUserDetailsService;

	@Test
	void testLoadUserByUsernameEmailSuccess() {
		Users user = new Users();
		user.setId(1L);
		user.setEmail("test@example.com");
		user.setMobileNo("1234567890");
		user.setHashedPassword("password123");

		when(usersRepository.getUsersByEmail(anyString())).thenReturn(user);

		UserDetails userDetails = myUserDetailsService.loadUserByUsername("test@example.com");

		assertNotNull(userDetails, "UserDetails should not be null");
		assertEquals("test@example.com", ((UsersPrincipal) userDetails).getUser().getEmail());

		verify(usersRepository).getUsersByEmail("test@example.com");
	}

	@Test
	void testLoadUserByUsernameUserNotFound() {
		UserDetails userDetails = myUserDetailsService.loadUserByUsername("notfound@example.com");
		assertNull(userDetails);
	}
}
