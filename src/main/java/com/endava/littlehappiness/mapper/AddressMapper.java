package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.entities.Address;

@Component
public class AddressMapper {
	public AddressDTO toAddressDTO(Address address) {
		AddressDTO dto = new AddressDTO();
		dto.setId(address.getId());
		dto.setAddress(address.getAddress());
		dto.setLandMark(address.getLandMark());
		dto.setCity(address.getCity());
		dto.setState(address.getState());
		dto.setPincode(address.getPincode());
		dto.setMobileNo(address.getMobileNo());
		return dto;
	}

	public Address toAddress(AddressDTO dto) {
		Address address = new Address();
		address.setId(dto.getId());
		address.setAddress(dto.getAddress());
		address.setLandMark(dto.getLandMark());
		address.setCity(dto.getCity());
		address.setState(dto.getState());
		address.setPincode(dto.getPincode());
		address.setMobileNo(dto.getMobileNo());
		return address;
	}
}
