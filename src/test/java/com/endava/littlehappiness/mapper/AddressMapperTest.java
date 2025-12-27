package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.AddressDTO;
import com.endava.littlehappiness.entities.Address;

class AddressMapperTest {

	private AddressMapper addressMapper;

	@BeforeEach
	void setUp() {
		addressMapper = new AddressMapper();
	}

	@Test
	void testToAddressDTO() {
		Address address = new Address();
		address.setId(1L);
		address.setAddress("Near Malimangal karyalaya");
		address.setLandMark("Songir");
		address.setCity("Dhule");
		address.setState("Maharashtra");
		address.setPincode(424309);
		address.setMobileNo("7776884803");

		AddressDTO dto = addressMapper.toAddressDTO(address);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("Near Malimangal karyalaya", dto.getAddress());
		assertEquals("Songir", dto.getLandMark());
		assertEquals("Dhule", dto.getCity());
		assertEquals("Maharashtra", dto.getState());
		assertEquals(424309, dto.getPincode());
		assertEquals("7776884803", dto.getMobileNo());
	}

	@Test
	void testToAddress() {
		AddressDTO dto = new AddressDTO();
		dto.setId(1L);
		dto.setAddress("Near Malimangal karyalaya");
		dto.setLandMark("Songir");
		dto.setCity("Dhule");
		dto.setState("Maharashtra");
		dto.setPincode(424309);
		dto.setMobileNo("7776884803");

		Address address = addressMapper.toAddress(dto);
		assertNotNull(address);
		assertEquals(1L, address.getId());
		assertEquals("Near Malimangal karyalaya", address.getAddress());
		assertEquals("Songir", address.getLandMark());
		assertEquals("Dhule", address.getCity());
		assertEquals("Maharashtra", address.getState());
		assertEquals(424309, address.getPincode());
		assertEquals("7776884803", address.getMobileNo());
	}
}
