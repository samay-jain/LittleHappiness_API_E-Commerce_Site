package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.InvoiceDTO;
import com.endava.littlehappiness.entities.Invoice;

@Component
public class InvoiceMapper {

	public InvoiceDTO toInvoiceDTO(Invoice invoice) {
		InvoiceDTO dto = new InvoiceDTO();
		dto.setId(invoice.getId());
		dto.setTotalItemPrice(invoice.getTotalItemPrice());
		dto.setItemDiscount(invoice.getItemDiscount());
		dto.setPlatformFees(invoice.getPlatformFees());
		dto.setCgst(invoice.getCgst());
		dto.setSgst(invoice.getSgst());
		dto.setCreatedOn(invoice.getCreatedOn());
		dto.setTotalAmountPaid(invoice.getTotalAmountPaid());
		return dto;
	}

	public Invoice toInvoice(InvoiceDTO dto) {
		Invoice invoice = new Invoice();
		invoice.setId(dto.getId());
		invoice.setTotalItemPrice(dto.getTotalItemPrice());
		invoice.setItemDiscount(dto.getItemDiscount());
		invoice.setPlatformFees(dto.getPlatformFees());
		invoice.setCgst(dto.getCgst());
		invoice.setSgst(dto.getSgst());
		invoice.setCreatedOn(dto.getCreatedOn());
		invoice.setTotalAmountPaid(dto.getTotalAmountPaid());
		return invoice;
	}

}
