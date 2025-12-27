package com.endava.littlehappiness.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.entities.Address;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.mapper.AddressMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.AddressRepository;
import com.endava.littlehappiness.repositories.UsersRepository;
import com.endava.littlehappiness.service.AddressService;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

/**
 * Handles all the requests related to Address entity and provides number of
 * methods to perform CRUD and other operations It implements AddressService
 * interface
 */
@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

	private final AddressRepository addressRepository;
	private final AddressMapper addressMapper;
	private final UsersMapper usersMapper;
	private final UsersRepository usersRepository;
	private final UserHelperServiceImpl userHelperService;

	/**
	 * Fetches all the address of the user
	 * 
	 * @return ApiResponse<List<AddressDTO>> - for success ApiResponse containing
	 *         List of all addresses - for failure ApiResponse containing an error
	 *         message
	 */
	@Override
	public ApiResponse<List<AddressDTO>> getAllAddressOfUser() {
		List<Address> addressList = userHelperService.getAllAddressOfUser();
		if (addressList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.ADDRESS_NOT_FOUND.getValue());

		return ApiResponse.success(ConstantLiterals.ADDRESS_FETCHED_SUCCESS.getValue(),
				addressList.stream().map(address -> {
					var addressDTO = addressMapper.toAddressDTO(address);
					if (Optional.ofNullable(address.getUser()).isPresent())
						addressDTO.setUser(usersMapper.toUsersDTO(address.getUser()));
					else
						addressDTO.setUser(null);

					return addressDTO;
				}).toList());
	}

	/**
	 * Saves multiple new address of user into the address repository
	 * 
	 * @param addressDTOs list of addresses
	 * @return ApiResponse<Boolean> - for success ApiResponse containing the true
	 *         response - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> addNewAddress(List<AddressDTO> addressDTOs) {
		if (addressDTOs.isEmpty())
			return ApiResponse.failure(ConstantLiterals.ADDRESS_SAVED_FAIL.getValue());

		Users user = userHelperService.getUser();
		if (Optional.ofNullable(user).isEmpty())
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());

		List<Address> addressList = addressDTOs.stream().map(addressDto -> {
			var address = addressMapper.toAddress(addressDto);
			address.setUser(user);
			address.setCreatedBy(user.getId());
			address.setCreatedOn(LocalDateTime.now());
			return address;
		}).toList();

		List<Address> savedAddressList = addressRepository.saveAll(addressList);

		if (savedAddressList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.ADDRESS_SAVED_FAIL.getValue());
		return ApiResponse.success(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), true);
	}

	/**
	 * Updates multiple address of user into the address repository
	 * 
	 * @param addressDTOs list of addresses
	 * @return ApiResponse<List<AddressDTO> - for success ApiResponse containing the
	 *         list of updated addresses - for failure ApiResponse containing an
	 *         error message
	 */
	@Override
	public ApiResponse<Boolean> editAddress(List<AddressDTO> addressDTOs) {
		if (addressDTOs.isEmpty())
			return ApiResponse.failure(ConstantLiterals.ADDRESS_UPDATE_FAIL.getValue());

		Users users = userHelperService.getUser();

		List<Address> addressList = addressDTOs.stream().map(addressDto -> {
			var address = addressMapper.toAddress(addressDto);
			address.setUser(users);

			var fetchedAddress = addressRepository.findById(addressDto.getId());
			if (fetchedAddress.isPresent()) {
				address.setCreatedBy(fetchedAddress.get().getCreatedBy());
				address.setCreatedOn(fetchedAddress.get().getCreatedOn());
			}
			address.setUpdatedBy(users.getId());
			address.setUpdatedOn(LocalDateTime.now());

			return address;
		}).toList();

		List<Address> updatedAddressList = addressRepository.saveAll(addressList);

		if (updatedAddressList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.ADDRESS_SAVED_FAIL.getValue());
		return ApiResponse.success(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), true);
	}

	/**
	 * Updates address of user into the address repository
	 * 
	 * @param addressDTO data object of the address containing the information to be
	 *                   updated
	 * @return ApiResponse<AddressDTO> - for success ApiResponse containing the true
	 *         value - for failure ApiResponse containing an error message
	 */
	@Override
	public ApiResponse<Boolean> editAddressById(AddressDTO addressDTO) {
		if (Optional.ofNullable(addressDTO).isEmpty())
			return ApiResponse.failure(ConstantLiterals.ADDRESS_UPDATE_FAIL.getValue());

		Users user = userHelperService.getUser();

		Address address = addressMapper.toAddress(addressDTO);
		address.setUpdatedBy(user.getId());
		address.setUpdatedOn(LocalDateTime.now());
		address.setUser(user);

		List<Address> savedAddress = user.getAddresses().stream().filter(userAddress -> userAddress.getId() == addressDTO.getId())
				.toList();
		if (savedAddress.isEmpty())
			return ApiResponse.failure(ConstantLiterals.ADDRESS_NOT_FOUND.getValue());
		else {
			address.setCreatedBy(savedAddress.get(0).getCreatedBy());
			address.setCreatedOn(savedAddress.get(0).getCreatedOn());
		}

		Address newSavedAddress = addressRepository.save(address);

		if (newSavedAddress.getId() != 0) {
			return ApiResponse.success(ConstantLiterals.ADDRESS_SAVED_SUCCESS.getValue(), true);
		} else {
			return ApiResponse.failure(ConstantLiterals.ADDRESS_UPDATE_FAIL.getValue());
		}
	}

	/**
	 * Permanently deletes an address of user using its addressId
	 * 
	 * @param addressId addressId is unique identifier for the address entity
	 * @return ApiResponse<Boolean> - for success ApiResponse containing boolean
	 *         value - for failure ApiResponse containing an error message
	 */
	@Transactional
	@Override
	public ApiResponse<Boolean> deleteAddress(long addressId) {
		if (addressId == 0)
			return ApiResponse.failure(ConstantLiterals.INVAID_INPUT.getValue());

		Users user = userHelperService.getUser();

		if (Optional.ofNullable(user).isEmpty()) {
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());
		}
		List<Address> address = user.getAddresses().stream().filter(userAddress -> userAddress.getId() == addressId).toList();
		if (address.isEmpty()) {
			return ApiResponse.failure(ConstantLiterals.ADDRESS_NOT_FOUND.getValue());
		}

		user.getAddresses().remove(address.get(0));
		addressRepository.deleteById(address.get(0).getId());
		usersRepository.save(user);

		return ApiResponse.success(ConstantLiterals.ADDRESS_DELETED_SUCCESS.getValue(), true);
	}
}
