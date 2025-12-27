package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class InvoiceDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private float totalItemPrice;
	private float itemDiscount;
	private float platformFees;
	private float cgst;
	private float sgst;
	private float totalAmountPaid;
	private LocalDateTime createdOn = LocalDateTime.now();
	private OrdersDTO orders;
}
