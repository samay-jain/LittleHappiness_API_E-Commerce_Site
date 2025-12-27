package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.endava.littlehappiness.config.PasswordEncoderConfig;
import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.dtos.RetailerDTO;
import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.entities.Address;
import com.endava.littlehappiness.entities.Cart;
import com.endava.littlehappiness.entities.Retailer;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.mapper.AddressMapper;
import com.endava.littlehappiness.mapper.CartMapper;
import com.endava.littlehappiness.mapper.RetailerMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.BearerToken;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.UsersPrincipal;
import com.endava.littlehappiness.repositories.UsersRepository;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

class UsersServiceImplTest {

	@Mock
	private UsersRepository usersRepository;
	@Mock
	private UsersMapper usersMapper;
	@Mock
	private CartMapper cartMapper;
	@Mock
	private RetailerMapper retailerMapper;
	@Mock
	private AddressMapper addressMapper;
	@Mock
	private JWTService jwtService;
	@Mock
	private AuthenticationManager authManager;
	@Mock
	private Authentication authentication;
	@Mock
	private SecurityContext securityContext;
	@Mock
	private UsersPrincipal usersPrincipal;
	@Mock
	private UserHelperServiceImpl userHelperService;
	@Mock
	private PasswordEncoderConfig passwordEncoderConfig;
	@Mock
	private Argon2PasswordEncoder mockEncoder;

	@InjectMocks
	private UsersServiceImpl usersService;

	private UsersDTO userDTO;
	private Users user;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		userDTO = new UsersDTO();
		userDTO.setEmail("test@example.com");
		userDTO.setHashedPassword("hashedPassword");
		userDTO.setRetailer(new RetailerDTO());
		userDTO.setAddresses(Arrays.asList(new AddressDTO()));

		user = new Users();
		user.setEmail("test@example.com");
		user.setHashedPassword("hashedPassword");

		user.setId(1);
		user.setAddresses(Arrays.asList(new Address()));
		user.setRetailer(new Retailer());
		user.setCart(new Cart());
		user.setRole("Customer");
		user.setHashedPassword("hashedPassword");
		usersPrincipal = new UsersPrincipal(user);
	}

	@Test
	void testValidateUserSuccess() {
		SecurityContextHolder.setContext(securityContext);
		when(securityContext.getAuthentication()).thenReturn(authentication);
		when(authentication.getPrincipal()).thenReturn(usersPrincipal);

		when(usersMapper.toUsers(userDTO)).thenReturn(user);
		when(authManager.authenticate(any())).thenReturn(authentication);
		when(authentication.isAuthenticated()).thenReturn(true);

		when(jwtService.generateToken(userDTO.getEmail())).thenReturn("mockToken");

		ApiResponse<BearerToken> response = usersService.validateUser(userDTO);

		assertTrue(response.success());
		assertEquals("mockToken", response.data().token());
		assertEquals("Customer", response.data().role());
		assertEquals(ConstantLiterals.TOKEN_GENERATED_SUCCESS.getValue(), response.message());
	}

	@Test
	void testValidateUserFailure() {
		when(usersMapper.toUsers(userDTO)).thenReturn(user);
		when(authManager.authenticate(any())).thenReturn(authentication);
		when(authentication.isAuthenticated()).thenReturn(false);

		ApiResponse<BearerToken> response = usersService.validateUser(userDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.INVALID_CREDENTIALS.getValue(), response.message());
	}

	@Test
	void testGetUserByEmailSuccess() {
		when(userHelperService.getUser()).thenReturn(user);

		when(usersMapper.toUsersDTO(user)).thenReturn(userDTO);

		ApiResponse<UsersDTO> response = usersService.getUserByEmail();

		assertTrue(response.success());
		assertEquals(userDTO, response.data());
		assertEquals(ConstantLiterals.USER_FETCHED_SUCCESS.getValue(), response.message());
	}

	@Test
	void testGetUserByEmailUserNotFound() {
		SecurityContextHolder.setContext(securityContext);
		when(securityContext.getAuthentication()).thenReturn(authentication);
		usersPrincipal.setUser(null);
		when(authentication.getPrincipal()).thenReturn(usersPrincipal);

		ApiResponse<UsersDTO> response = usersService.getUserByEmail();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testGetAllUsersSuccess() {
		Users user1 = new Users();
		user1.setAddresses(Arrays.asList(new Address()));
		UsersDTO userDTO1 = new UsersDTO();
		when(usersRepository.findAll()).thenReturn(List.of(user1));
		when(usersMapper.toUsersDTO(user1)).thenReturn(userDTO1);

		ApiResponse<List<UsersDTO>> response = usersService.getAllUsers();

		assertTrue(response.success());
		assertEquals(1, response.data().size());
		assertEquals(userDTO1, response.data().get(0));
	}

	@Test
	void testGetAllUsersNoUsers() {
		when(usersRepository.findAll()).thenReturn(List.of());

		ApiResponse<List<UsersDTO>> response = usersService.getAllUsers();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testAddNewUserUserAlreadyExists() {
		when(usersRepository.getUsersByEmail(anyString())).thenReturn(user);

		ApiResponse<Boolean> response = usersService.addNewUser(userDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_ALREADY_EXISTS.getValue(), response.message());
	}

	@Test
	void testAddNewUserSuccess() {
		user = mock();
		passwordEncoderConfig = mock(PasswordEncoderConfig.class);
		mockEncoder = mock(Argon2PasswordEncoder.class);

	    when(passwordEncoderConfig.getDefaultPasswordEncoder()).thenReturn(mockEncoder);
	    when(mockEncoder.encode(any(CharSequence.class))).thenReturn("hashedPassword");

		when(usersRepository.getUsersByEmail(anyString())).thenReturn(null);
		when(usersRepository.getUsersByMobileNo(anyString())).thenReturn(null);
		when(usersMapper.toUsers(userDTO)).thenReturn(user);
		when(usersRepository.save(user)).thenReturn(user);

		when(user.getAddresses()).thenReturn(Arrays.asList(new Address()));
		when(user.getHashedPassword()).thenReturn("hashedPassword");
		when(user.getRetailer()).thenReturn(new Retailer());
		when(user.getId()).thenReturn(1L);
		ApiResponse<Boolean> response = usersService.addNewUser(userDTO);

		assertTrue(response.success());
		assertTrue(response.data());
		assertEquals(ConstantLiterals.USER_CREATED.getValue(), response.message());
	}

	@Test
	void testAddNewUserFailure() {
		user = mock();
		BCryptPasswordEncoder encoder = mock();

		when(usersRepository.getUsersByEmail(anyString())).thenReturn(null);
		when(usersRepository.getUsersByMobileNo(anyString())).thenReturn(null);
		when(usersMapper.toUsers(userDTO)).thenReturn(user);
		when(usersRepository.save(user)).thenReturn(user);

		when(user.getAddresses()).thenReturn(Arrays.asList(new Address()));
		when(user.getHashedPassword()).thenReturn("hashedPassword");
		when(encoder.encode(any(String.class))).thenReturn("hashedPassword");
		when(user.getRetailer()).thenReturn(new Retailer());
		when(user.getId()).thenReturn(0L);
		ApiResponse<Boolean> response = usersService.addNewUser(userDTO);

		assertFalse(response.success());
		assertNull(response.data());
		assertEquals(ConstantLiterals.USER_CREATE_FAIL.getValue(), response.message());
	}

	@Test
	void testEditUserFailureUserDetailsUpdateFail() {
		when(usersMapper.toUsers(userDTO)).thenReturn(user);
		when(usersRepository.save(user)).thenReturn(user);

		when(usersMapper.toUsersDTO(any(Users.class))).thenReturn(userDTO);
		when(usersRepository.findById(anyLong())).thenReturn(Optional.empty());

		when(retailerMapper.toRetailer(any(RetailerDTO.class))).thenReturn(new Retailer());

		ApiResponse<Boolean> response = usersService.editUser(userDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_DETAILS_UPDATE_FAIL.getValue(), response.message());
	}

	@Test
	void testEditUserSuccess() {
		user = mock();
		when(usersRepository.save(user)).thenReturn(user);
		userDTO.setId(1);
		when(usersMapper.toUsersDTO(any(Users.class))).thenReturn(userDTO);
		when(usersRepository.findById(anyLong())).thenReturn(Optional.of(user));
		when(usersMapper.toUsers(userDTO)).thenReturn(user);
		when(user.getRetailer()).thenReturn(new Retailer());

		ApiResponse<Boolean> response = usersService.editUser(userDTO);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.USER_DETAILS_UPDATED.getValue(), response.message());
	}

	@Test
	void testEditUserFailureUserNotFound() {
		ApiResponse<Boolean> response = usersService.editUser(null);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testDeleteUserUserNotFound() {
		when(usersRepository.findById(anyLong())).thenReturn(Optional.empty());

		ApiResponse<Boolean> response = usersService.deleteUser(1L);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void testDeleteUserSuccess() {
		when(usersRepository.findById(anyLong())).thenReturn(Optional.of(user));
		when(usersRepository.save(user)).thenReturn(user);

		ApiResponse<Boolean> response = usersService.deleteUser(1L);

		assertTrue(response.success());
		assertTrue(response.data());
		assertEquals(ConstantLiterals.USER_DELETED.getValue(), response.message());
	}
}
