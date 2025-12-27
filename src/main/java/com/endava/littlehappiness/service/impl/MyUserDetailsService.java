package com.endava.littlehappiness.service.impl;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.models.UsersPrincipal;
import com.endava.littlehappiness.repositories.UsersRepository;

import lombok.RequiredArgsConstructor;

/**
 * Contains important method like loadUserByUsername which is very important for
 * Spring Security It implements UserDetailsService interface
 */
@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

	private final UsersRepository usersRepository;

	/**
	 * Fetches user details from repository using key(email or password) and returns
	 * the UsersPrincipal object
	 * 
	 * @param key key can be email or mobile number
	 * @return UserDetails (UsersPricipal) object containing all the information
	 *         about the User
	 * @throws ResourceNotFoundException when user is not found in the user
	 *                                   repository
	 */
	@Override
	public UserDetails loadUserByUsername(String key) {
		Users user = usersRepository.getUsersByEmail(key);
		if (Optional.ofNullable(user).isEmpty()) {
			return null;
		}
		return new UsersPrincipal(user);
	}
}
