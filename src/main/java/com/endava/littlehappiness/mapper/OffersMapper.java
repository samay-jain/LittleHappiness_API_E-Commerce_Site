package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.OffersDTO;
import com.endava.littlehappiness.entities.Offers;

@Component
public class OffersMapper {
	public OffersDTO toOffersDTO(Offers offers) {
		OffersDTO dto = new OffersDTO();
		dto.setActive(offers.isActive());
		dto.setDiscountName(offers.getDiscountName());
		dto.setDiscountType(offers.getDiscountType());
		dto.setDiscountValue(offers.getDiscountValue());
		dto.setId(offers.getId());
		dto.setMinOrderValue(offers.getMinOrderValue());
		return dto;
	}

	public Offers toOffers(OffersDTO dto) {
		Offers offers = new Offers();
		offers.setActive(dto.isActive());
		offers.setDiscountName(dto.getDiscountName());
		offers.setDiscountType(dto.getDiscountType());
		offers.setDiscountValue(dto.getDiscountValue());
		offers.setId(dto.getId());
		offers.setMinOrderValue(dto.getMinOrderValue());
		return offers;
	}
}
