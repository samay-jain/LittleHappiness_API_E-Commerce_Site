package com.endava.littlehappiness.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.endava.littlehappiness.config.PasswordEncoderConfig;
import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.entities.Cart;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.enums.IsActiveStatus;
import com.endava.littlehappiness.mapper.AddressMapper;
import com.endava.littlehappiness.mapper.CartMapper;
import com.endava.littlehappiness.mapper.RetailerMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.BearerToken;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.UsersPrincipal;
import com.endava.littlehappiness.repositories.UsersRepository;
import com.endava.littlehappiness.service.UsersService;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import jakarta.persistence.Transient;
import lombok.RequiredArgsConstructor;

/**
 * Processes user related requests and provides necessary data It implements
 * UsersService interface
 */

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {

	private final UsersRepository usersRepository;
	private final UsersMapper usersMapper;
	private final AddressMapper addressMapper;
	private final CartMapper cartMapper;
	private final RetailerMapper retailerMapper;
	private final JWTService jwtService;
	private final AuthenticationManager authManager;

	private final PasswordEncoderConfig encoder;
	private final UserHelperServiceImpl userHelperService;

	/**
	 * Validates the user using email and password.
	 * 
	 * @param userDTO user data object
	 * @return ApiResponse containing BearerToken for success condition.
	 */
	public ApiResponse<BearerToken> validateUser(UsersDTO userDTO) {
		Users users = usersMapper.toUsers(userDTO);
		String email = users.getEmail().strip();

		if (Optional.ofNullable(email).isEmpty() || email.isBlank())
			return ApiResponse.failure(ConstantLiterals.INVALID_CREDENTIALS.getValue());

		Authentication authentication = authManager
				.authenticate(new UsernamePasswordAuthenticationToken(email, users.getHashedPassword()));

		if (authentication.isAuthenticated()) {
			BearerToken bearerToken = new BearerToken(jwtService.generateToken(email),
					((UsersPrincipal) authentication.getPrincipal()).getUserRole(),
					ConstantLiterals.TOKEN_GENERATED_SUCCESS.getValue());
			return ApiResponse.success(ConstantLiterals.TOKEN_GENERATED_SUCCESS.getValue(), bearerToken);
		} else
			return ApiResponse.failure(ConstantLiterals.INVALID_CREDENTIALS.getValue());
	}

	/**
	 * Fetches and returns the User data object from the database
	 * 
	 * @param token token generated after successful login
	 * @return ApiResponse<UsersDTO> - for success ApiResponse containing User data
	 *         object in success scenario - for failure condition ApiResponse
	 *         containing an error message
	 */
	@Override
	public ApiResponse<UsersDTO> getUserByEmail() {
		Users user = userHelperService.getUser();

		if (Optional.ofNullable(user).isEmpty())
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());

		UsersDTO dto = usersMapper.toUsersDTO(user);

		if (Optional.ofNullable(user.getRetailer()).isPresent())
			dto.setRetailer(retailerMapper.toRetailerDTO(user.getRetailer()));

		dto.setAddresses(user.getAddresses().stream().map(addressMapper::toAddressDTO).toList());

		if (Optional.ofNullable(user.getCart()).isEmpty())
			dto.setCart(cartMapper.toCartDTO(user.getCart()));

		return ApiResponse.success(ConstantLiterals.USER_FETCHED_SUCCESS.getValue(), dto);
	}

	/**
	 * fetches and returns all the user data objects
	 * 
	 * @return ApiResponse<List<UsersDTO>> - for success ApiResponse of List of all
	 *         User data objects in success scenario - for failure ApiResponse
	 *         containing an error message
	 */
	@Override
	public ApiResponse<List<UsersDTO>> getAllUsers() {
		List<Users> allUsers = usersRepository.findAll();
		if (allUsers.isEmpty())
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());

		List<UsersDTO> usersDTOs = allUsers.stream().map(user -> {
			UsersDTO dto = usersMapper.toUsersDTO(user);
			dto.setAddresses(user.getAddresses().stream().map(addressMapper::toAddressDTO).toList());
			return dto;
		}).toList();
		return ApiResponse.success(ConstantLiterals.USER_FETCHED_SUCCESS.getValue(), usersDTOs);
	}

	/**
	 * Creates and adds new user into the database and returns the boolean success
	 * response
	 * 
	 * @param UsersDTO user data object to be saved into the database
	 * @return ApiResponse<Boolean> - for success ApiResponse containing the boolean
	 *         value true - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> addNewUser(UsersDTO dto) {
		if (usersRepository.getUsersByEmail(dto.getEmail()) != null
				|| usersRepository.getUsersByMobileNo(dto.getMobileNo()) != null)
			return ApiResponse.failure(ConstantLiterals.USER_ALREADY_EXISTS.getValue());

		Users user = usersMapper.toUsers(dto);
		user.setHashedPassword(encoder.getDefaultPasswordEncoder().encode(user.getHashedPassword()));
		user.setStatus(IsActiveStatus.ACTIVE);
		user.setAddresses(dto.getAddresses().stream().map(addressMapper::toAddress).toList());

		user.getAddresses().forEach(address -> address.setUser(user));

		if (Optional.ofNullable(dto.getRetailer()).isPresent()) {
			user.setRetailer(retailerMapper.toRetailer(dto.getRetailer()));
			user.getRetailer().setUser(user);
		}

		user.setCreatedOn(LocalDateTime.now());
		user.getAddresses().forEach(address -> {
			address.setCreatedBy(user.getId());
			address.setCreatedOn(LocalDateTime.now());
		});
		if (Optional.ofNullable(user.getRetailer()).isPresent()) {
			user.getRetailer().setCreatedBy(user.getId());
			user.getRetailer().setCreatedOn(LocalDateTime.now());
		}

		Cart cart = new Cart();
		cart.setCreatedBy(user.getId());
		cart.setCreatedOn(LocalDateTime.now());
		cart.setUser(user);
		user.setCart(cart);

		Users savedUser = usersRepository.save(user);

		if (savedUser.getId() != 0)
			return ApiResponse.success(ConstantLiterals.USER_CREATED.getValue(), true);
		else
			return ApiResponse.failure(ConstantLiterals.USER_CREATE_FAIL.getValue());
	}

	/**
	 * edits the existing user data present in the database with the help of User
	 * data object received as parameter
	 * 
	 * @param UsersDTO user data object containing data to be replaced with
	 * @return ApiResponse<Boolean> - for success ApiResponse containing the boolean
	 *         value true - for failure ApiResponse containing an error message
	 */
	@Transient
	@Override
	public ApiResponse<Boolean> editUser(UsersDTO dto) {
		if (Optional.ofNullable(dto).isEmpty())
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());

		dto.setStatus(IsActiveStatus.ACTIVE);

		Users user = usersMapper.toUsers(dto);

		user.setUpdatedOn(LocalDateTime.now());

		Optional<Users> userFetchedFromUsersDB = usersRepository.findById(user.getId());
		if (userFetchedFromUsersDB.isPresent())
			user.setCreatedOn(userFetchedFromUsersDB.get().getCreatedOn());

		if (Optional.ofNullable(dto.getRetailer()).isPresent()) {
			user.setRetailer(retailerMapper.toRetailer(dto.getRetailer()));
			user.getRetailer().setUser(user);
		}

		Users savedUser = usersRepository.save(user);
		UsersDTO usersDTO = usersMapper.toUsersDTO(savedUser);
		if (usersDTO.getId() != 0)
			return ApiResponse.success(ConstantLiterals.USER_DETAILS_UPDATED.getValue(), true);
		else
			return ApiResponse.failure(ConstantLiterals.USER_DETAILS_UPDATE_FAIL.getValue());
	}

	/**
	 * changes the isActiveStatus of the User data object in the database to perform
	 * soft delete operation
	 * 
	 * @param id userId of the user to be deleted
	 * @return ApiResponse<Boolean> - for success, ApiResponse of Boolean value -
	 *         for failure, ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> deleteUser(long id) {
		Optional<Users> fetchedUser = usersRepository.findById(id);
		Users users;
		if (fetchedUser.isEmpty())
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());
		else {
			users = fetchedUser.get();
		}
		users.setUpdatedOn(LocalDateTime.now());
		users.setStatus(IsActiveStatus.INACTIVE);
		usersRepository.save(users);
		
		return ApiResponse.success(ConstantLiterals.USER_DELETED.getValue(), true);
	}
}
