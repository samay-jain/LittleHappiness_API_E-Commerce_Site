package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.RetailerDTO;
import com.endava.littlehappiness.entities.Retailer;

class RetailerMapperTest {
	private RetailerMapper mapper;

	@BeforeEach
	void setup() {
		this.mapper = new RetailerMapper();
	}

	@Test
	void testToRetailerDTO() {
		Retailer retailer = new Retailer();
		retailer.setId(1L);
		retailer.setCompanyName("Samay's Company");
		retailer.setPanNo("CFTPL9223W");
		retailer.setGstNumber("GSTNUMBER");

		RetailerDTO dto = mapper.toRetailerDTO(retailer);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("Samay's Company", dto.getCompanyName());
		assertEquals("CFTPL9223W", dto.getPanNo());
		assertEquals("GSTNUMBER", dto.getGstNumber());
	}

	@Test
	void testToRetailer() {
		RetailerDTO dto = new RetailerDTO();
		dto.setId(2L);
		dto.setCompanyName("Kalash's Company");
		dto.setPanNo("CFTPL9223W");
		dto.setGstNumber("GSTNUMBER");

		Retailer retailer = mapper.toRetailer(dto);

		assertNotNull(retailer);
		assertEquals(2L, retailer.getId());
		assertEquals("Kalash's Company", retailer.getCompanyName());
		assertEquals("CFTPL9223W", retailer.getPanNo());
		assertEquals("GSTNUMBER", retailer.getGstNumber());
	}
}
