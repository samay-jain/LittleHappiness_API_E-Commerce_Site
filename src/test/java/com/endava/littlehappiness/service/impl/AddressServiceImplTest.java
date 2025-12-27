package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.entities.Address;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.mapper.AddressMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.AddressRepository;
import com.endava.littlehappiness.repositories.UsersRepository;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

@ExtendWith(MockitoExtension.class)
class AddressServiceImplTest {

	@Mock
	private AddressRepository addressRepository;
	@Mock
	private AddressMapper addressMapper;
	@Mock
	private UsersMapper usersMapper;
	@Mock
	private UsersRepository usersRepository;
	@Mock
	private UserHelperServiceImpl userHelperService;

	@InjectMocks
	private AddressServiceImpl addressService;

	private Users testUser;
	private Address testAddress;
	private AddressDTO testAddressDTO;

	@BeforeEach
	void setUp() {
		testUser = new Users();
		testUser.setId(1L);

		testAddress = new Address();
		testAddress.setId(100L);
		testAddress.setUser(testUser);
		testAddress.setCreatedBy(1L);
		testAddress.setCreatedOn(LocalDateTime.now());

		testAddressDTO = new AddressDTO();
		testAddressDTO.setId(100L);

		ArrayList<Address> addressList = new ArrayList<>();
		addressList.add(testAddress);
		addressList.add(testAddress);
		addressList.add(testAddress);

		testUser.setAddresses(addressList);
	}

	@Test
	void getAllAddressOfUserShouldReturnSuccessWhenUserHasAddresses() {
		when(userHelperService.getAllAddressOfUser()).thenReturn(testUser.getAddresses());

		when(addressMapper.toAddressDTO(any())).thenReturn(testAddressDTO);
		when(usersMapper.toUsersDTO(any())).thenReturn(null);

		ApiResponse<List<AddressDTO>> response = addressService.getAllAddressOfUser();

		assertTrue(response.success());
		assertEquals(ConstantLiterals.ADDRESS_FETCHED_SUCCESS.getValue(), response.message());
	}

	@Test
	void getAllAddressOfUserShouldReturnFailureWhenUserHasNoAddresses() {

		when(userHelperService.getAllAddressOfUser()).thenReturn(Arrays.asList());

		testUser.setAddresses(List.of());

		ApiResponse<List<AddressDTO>> response = addressService.getAllAddressOfUser();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void addNewAddressShouldReturnSuccessWhenValidAddressesProvided() {
		when(userHelperService.getUser()).thenReturn(testUser);

		when(addressMapper.toAddress(any())).thenReturn(testAddress);
		when(addressRepository.saveAll(any())).thenReturn(List.of(testAddress));

		ApiResponse<Boolean> response = addressService.addNewAddress(List.of(testAddressDTO));
		assertTrue(response.success());
		assertEquals(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), response.message());
	}

	@Test
	void addNewAddressfailureUserNotFound() {
		when(userHelperService.getUser()).thenReturn(null);

		ApiResponse<Boolean> response = addressService.addNewAddress(List.of(testAddressDTO));
		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void addNewAddressShouldReturnFailureWhenAddressesListIsNull() {
		ApiResponse<Boolean> response = addressService.addNewAddress(new ArrayList<>());

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_SAVED_FAIL.getValue(), response.message());
	}

	@Test
	void addNewAddressShouldReturnFailureWhenSaveFails() {
		when(userHelperService.getUser()).thenReturn(testUser);
		when(addressMapper.toAddress(any())).thenReturn(testAddress);
		when(addressRepository.saveAll(any())).thenReturn(List.of());

		ApiResponse<Boolean> response = addressService.addNewAddress(List.of(testAddressDTO));

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_SAVED_FAIL.getValue(), response.message());
	}

	@Test
	void editAddressShouldReturnSuccessWhenValidAddressesProvided() {
		when(userHelperService.getUser()).thenReturn(testUser);
		when(addressMapper.toAddress(any())).thenReturn(testAddress);
		when(addressRepository.findById(anyLong())).thenReturn(Optional.of(testAddress));
		when(addressRepository.saveAll(any())).thenReturn(List.of(testAddress));

		ApiResponse<Boolean> response = addressService.editAddress(List.of(testAddressDTO));

		assertTrue(response.success());
		assertEquals(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), response.message());
	}

	@Test
	void editAddressShouldReturnFailureWhenAddressesListIsNull() {
		ApiResponse<Boolean> response = addressService.editAddress(new ArrayList<>());

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_UPDATE_FAIL.getValue(), response.message());
	}

	@Test
	void editAddressByIdShouldReturnSuccessWhenValidAddressProvided() {
		when(userHelperService.getUser()).thenReturn(testUser);

		when(addressMapper.toAddress(any())).thenReturn(testAddress);
		when(addressRepository.save(any())).thenReturn(testAddress);

		ApiResponse<Boolean> response = addressService.editAddressById(testAddressDTO);

		assertTrue(response.success());
		assertEquals(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), response.message());
	}

	@Test
	void editAddressByIdfailureAddressUpdateFail() {
		ApiResponse<Boolean> response = addressService.editAddressById(null);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_UPDATE_FAIL.getValue(), response.message());
	}

	@Test
	void editAddressByIdShouldReturnFailureWhenAddressNotFound() {
		testUser.setAddresses(List.of());

		when(userHelperService.getUser()).thenReturn(testUser);

		when(addressMapper.toAddress(testAddressDTO)).thenReturn(testAddress);

		ApiResponse<Boolean> response = addressService.editAddressById(testAddressDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void editAddressByIdShouldReturnFailureWhenSavedAddressIdIsZero() {
		testUser = new Users();
		testUser.setId(1L);

		Address existingAddress = new Address();
		existingAddress.setId(1L);

		testUser.setAddresses(List.of(existingAddress));

		when(userHelperService.getUser()).thenReturn(testUser);

		testAddressDTO = new AddressDTO();
		testAddressDTO.setId(1L);

		testAddress = new Address();
		testAddress.setId(1L);
		when(addressMapper.toAddress(any())).thenReturn(testAddress);

		Address savedAddress = new Address();
		savedAddress.setId(0L);

		when(addressRepository.save(any(Address.class))).thenReturn(savedAddress);

		ApiResponse<Boolean> response = addressService.editAddressById(testAddressDTO);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_UPDATE_FAIL.getValue(), response.message());
	}

	@Test
	void deleteAddressShouldReturnSuccessWhenValidAddressIdProvided() {
		when(userHelperService.getUser()).thenReturn(testUser);

		when(usersRepository.save(any())).thenReturn(testUser);

		ApiResponse<Boolean> response = addressService.deleteAddress(100L);
		assertTrue(response.success());
		assertEquals(ConstantLiterals.ADDRESS_DELETED_SUCCESS.getValue(), response.message());
	}

	@Test
	void deleteAddressShouldReturnFailureWhenAddressNotFound() {
		when(userHelperService.getUser()).thenReturn(testUser);
		ApiResponse<Boolean> response = addressService.deleteAddress(999L);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.ADDRESS_NOT_FOUND.getValue(), response.message());
	}

	@Test
	void deleteAddressShouldReturnFailureWhenInvalidAddressId() {
		ApiResponse<Boolean> response = addressService.deleteAddress(0);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.INVAID_INPUT.getValue(), response.message());
	}

	@Test
	void deleteAddressShouldReturnFailureWhenUserIsNull() {
		ApiResponse<Boolean> response = addressService.deleteAddress(100L);

		assertFalse(response.success());
		assertEquals(ConstantLiterals.USER_NOT_FOUND.getValue(), response.message());
	}

}
