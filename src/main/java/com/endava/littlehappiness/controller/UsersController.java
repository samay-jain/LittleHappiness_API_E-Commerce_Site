package com.endava.littlehappiness.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.BearerToken;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.UsersServiceImpl;

/**
 * Handles all the requests related to User entity and provides the methods to
 * interact with User Service to perform required operations
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_USERS)
@RequiredArgsConstructor
public class UsersController {

	private final UsersServiceImpl usersService;

	/**
	 * Handles request to register a new User in the system
	 * 
	 * @param dto Users data object containing required information about the user
	 * @return ResponseEntity<ApiResponse<Boolean>> returns response containing the
	 *         boolean value
	 */
	@PostMapping(path = Routes.USER_REGISTRATION, consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
			MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<ApiResponse<Boolean>> addNewUser(@RequestBody UsersDTO dto) {
		return new ResponseEntity<>(usersService.addNewUser(dto), HttpStatus.OK);
	}

	/**
	 * Verifies the user by using user credentials
	 * 
	 * @param userDTO users data object containing email and password of the user
	 * @return ResponseEntity<ApiResponse<BearerToken>> - for success response containing
	 *         Bearertoken - for failure response containing error message
	 */
	@PostMapping(path = Routes.USER_LOGIN)
	public ResponseEntity<ApiResponse<BearerToken>> login(@RequestBody UsersDTO userDTO) {
		return new ResponseEntity<>(usersService.validateUser(userDTO), HttpStatus.OK);
	}

	/**
	 * handles the get User data request by using the token
	 * 
	 * @param authorizationHeader header containing the valid authentication token
	 * @return ResponseEntity<ApiResponse<UsersDTO>> - for success response
	 *         containing the user data object - for failure response containing an
	 *         error message
	 */
	@GetMapping
	public ResponseEntity<ApiResponse<UsersDTO>> getUser() {
		return new ResponseEntity<>(usersService.getUserByEmail(), HttpStatus.OK);
	}

	/**
	 * Handles the request to edit user data into the system.
	 * 
	 * @param dto user data object containing the updated information
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PutMapping(path = Routes.UPDATE_USER_PROFILE, consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
			MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<ApiResponse<Boolean>> editUserProfile(@RequestBody UsersDTO dto) {
		return new ResponseEntity<>(usersService.editUser(dto), HttpStatus.OK);
	}

	/**
	 * Handles the request to soft delete the User from the system
	 * 
	 * @param id userId of the user to be deleted
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@DeleteMapping
	public ResponseEntity<ApiResponse<Boolean>> deleteUser(@RequestParam long id) {
		return new ResponseEntity<>(usersService.deleteUser(id), HttpStatus.OK);
	}
}
