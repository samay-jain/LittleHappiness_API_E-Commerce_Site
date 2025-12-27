package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.OffersDTO;
import com.endava.littlehappiness.entities.Offers;

class OffersMapperTest {

	private OffersMapper offersMapper;

	@BeforeEach
	void setUp() {
		offersMapper = new OffersMapper();
	}

	@Test
	void testToOffersDTO() {
		Offers offers = new Offers();
		offers.setId(1L);
		offers.setActive(true);
		offers.setDiscountName("New Year Sale");
		offers.setDiscountType("Percentage");
		offers.setDiscountValue("20.00");
		offers.setMinOrderValue("100.00");

		OffersDTO dto = offersMapper.toOffersDTO(offers);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertTrue(dto.isActive());
		assertEquals("New Year Sale", dto.getDiscountName());
		assertEquals("Percentage", dto.getDiscountType());
		assertEquals("20.00", dto.getDiscountValue());
		assertEquals("100.00", dto.getMinOrderValue());
	}

	@Test
	void testToOffers() {
		OffersDTO dto = new OffersDTO();
		dto.setId(2L);
		dto.setActive(false);
		dto.setDiscountName("Summer Sale");
		dto.setDiscountType("Flat");
		dto.setDiscountValue("50.00");
		dto.setMinOrderValue("200.00");

		Offers offers = offersMapper.toOffers(dto);

		assertNotNull(offers);
		assertEquals(2L, offers.getId());
		assertFalse(offers.isActive());
		assertEquals("Summer Sale", offers.getDiscountName());
		assertEquals("Flat", offers.getDiscountType());
		assertEquals("50.00", offers.getDiscountValue());
		assertEquals("200.00", offers.getMinOrderValue());
	}
}
