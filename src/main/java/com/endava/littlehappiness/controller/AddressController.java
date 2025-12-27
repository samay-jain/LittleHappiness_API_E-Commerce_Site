package com.endava.littlehappiness.controller;

import java.util.List;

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

import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.AddressServiceImpl;

/**
 * Handles all the API Call requests related to the Address entity and also
 * provides various methods to interact with Address Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_ADDRESS)
@RequiredArgsConstructor
public class AddressController {

	private final AddressServiceImpl addressService;

	/**
	 * Handles request to fetch all the address of the user using authentication
	 * token
	 * 
	 * @return ResponseEntity<ApiResponse<List<AddressDTO>>> response containing the
	 *         ApiResponse
	 */
	@GetMapping(path = Routes.ALL)
	public ResponseEntity<ApiResponse<List<AddressDTO>>> getAllAddresses() {
		return new ResponseEntity<>(addressService.getAllAddressOfUser(),HttpStatus.OK);
	}

	/**
	 * handles the request to add new addresses of the user in the system
	 * 
	 * @param addressList List of all new address to be added
	 * @return ResponseEntity<ApiResponse<List<AddressDTO>>> response containing the
	 *         ApiResponse
	 */
	@PostMapping(path = Routes.NEWADDRESS, consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
			MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<ApiResponse<Boolean>> addNewAddress(@RequestBody List<AddressDTO> addressList) {
		return new ResponseEntity<>(addressService.addNewAddress(addressList), HttpStatus.OK);
	}

	/**
	 * handles the request to edit the address in the system
	 * 
	 * @param addressList list of updated address
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PutMapping(path = Routes.EDITADDRESS, consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
			MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<ApiResponse<Boolean>> editAddresses(@RequestBody List<AddressDTO> addressList) {
		return new ResponseEntity<>(addressService.editAddress(addressList), HttpStatus.OK);
	}
	
	/**
	 * handles the request to edit the address in the system
	 * 
	 * @param addressDTO of updated address
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@PutMapping(path = Routes.EDIT_ADDRESS_BY_ID)
	public ResponseEntity<ApiResponse<Boolean>> editIndividualAddress(@RequestBody AddressDTO addressDTO)
	{
		return new ResponseEntity<>(addressService.editAddressById(addressDTO), HttpStatus.OK); 
	}

	/**
	 * handles the request to delete the particular address of the user
	 * 
	 * @param addressId id of the address
	 * @return ResponseEntity<ApiResponse<Boolean>> response containing the
	 *         ApiResponse
	 */
	@DeleteMapping(path = Routes.DELETEADDRESS)
	public ResponseEntity<ApiResponse<Boolean>> deleteAddress(@RequestParam long addressId) {
		return new ResponseEntity<>(addressService.deleteAddress(addressId), HttpStatus.OK);
	}
}
