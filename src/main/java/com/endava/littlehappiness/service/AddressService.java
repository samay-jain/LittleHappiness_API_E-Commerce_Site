package com.endava.littlehappiness.service;

import java.util.List;

import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface AddressService {
	ApiResponse<List<AddressDTO>>  getAllAddressOfUser();
	ApiResponse<Boolean> addNewAddress(List<AddressDTO> addressDTO);
	ApiResponse<Boolean> editAddressById(AddressDTO addressDTO);
	ApiResponse<Boolean> editAddress(List<AddressDTO> addressDTO);
	ApiResponse<Boolean> deleteAddress(long addressId);
}
