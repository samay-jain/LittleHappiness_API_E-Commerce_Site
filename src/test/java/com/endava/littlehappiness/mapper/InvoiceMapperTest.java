package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.InvoiceDTO;
import com.endava.littlehappiness.entities.Invoice;

class InvoiceMapperTest {

	private InvoiceMapper invoiceMapper;

	@BeforeEach
	void setUp() {
		invoiceMapper = new InvoiceMapper();
	}

	@Test
	void testToInvoiceDTO() {
		Invoice invoice = new Invoice();
		invoice.setId(1L);
		invoice.setTotalItemPrice(100.50F);
		invoice.setItemDiscount(10.00F);
		invoice.setPlatformFees(5.00F);
		invoice.setCgst(2.50F);
		invoice.setSgst(2.50F);
		invoice.setCreatedOn(LocalDateTime.of(2025, 02, 28, 11, 14));
		invoice.setTotalAmountPaid(90.50F);

		InvoiceDTO dto = invoiceMapper.toInvoiceDTO(invoice);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals(100.50, dto.getTotalItemPrice());
		assertEquals(10.00, dto.getItemDiscount());
		assertEquals(5.00, dto.getPlatformFees());
		assertEquals(2.50, dto.getCgst());
		assertEquals(2.50, dto.getSgst());
		assertEquals(LocalDateTime.of(2025, 02, 28, 11, 14), dto.getCreatedOn());
		assertEquals(90.50, dto.getTotalAmountPaid());
	}

	@Test
	void testToInvoice() {
		InvoiceDTO dto = new InvoiceDTO();
		dto.setId(2L);
		dto.setTotalItemPrice(200.75F);
		dto.setItemDiscount(20.00F);
		dto.setPlatformFees(10.00F);
		dto.setCgst(5.00F);
		dto.setSgst(5.00F);
		dto.setCreatedOn(LocalDateTime.of(2025, 02, 28, 11, 15));
		dto.setTotalAmountPaid(185.75F);

		Invoice invoice = invoiceMapper.toInvoice(dto);

		assertNotNull(invoice);
		assertEquals(2L, invoice.getId());
		assertEquals(200.75, invoice.getTotalItemPrice());
		assertEquals(20.00, invoice.getItemDiscount());
		assertEquals(10.00, invoice.getPlatformFees());
		assertEquals(5.00, invoice.getCgst());
		assertEquals(5.00, invoice.getSgst());
		assertEquals(LocalDateTime.of(2025, 02, 28, 11, 15), invoice.getCreatedOn());
		assertEquals(185.75, invoice.getTotalAmountPaid());
	}
}
