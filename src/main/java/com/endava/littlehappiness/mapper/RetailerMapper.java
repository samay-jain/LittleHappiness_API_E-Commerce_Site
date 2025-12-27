package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.RetailerDTO;
import com.endava.littlehappiness.entities.Retailer;

@Component
public class RetailerMapper {
	public RetailerDTO toRetailerDTO(Retailer retailer) {
		RetailerDTO dto = new RetailerDTO();
		dto.setCompanyName(retailer.getCompanyName());
		dto.setGstNumber(retailer.getGstNumber());
		dto.setId(retailer.getId());
		dto.setPanNo(retailer.getPanNo());

		return dto;
	}

	public Retailer toRetailer(RetailerDTO dto) {
		Retailer retailer = new Retailer();
		retailer.setCompanyName(dto.getCompanyName());
		retailer.setGstNumber(dto.getGstNumber());
		retailer.setId(dto.getId());
		retailer.setPanNo(dto.getPanNo());
		return retailer;
	}
}
