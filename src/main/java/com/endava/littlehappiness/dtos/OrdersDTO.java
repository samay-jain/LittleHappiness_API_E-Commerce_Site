package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class OrdersDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private LocalDateTime dateAndTime;
	private double totalAmount;
	private UsersDTO user;
	private OffersDTO offer;
	private List<ReviewDTO> review;
	private List<TransactionsDTO>transactions;
	private List<OrderProductAgeColorImageDTO>orderProducts;
	
	private InvoiceDTO invoice;
	
	private AddressDTO address;
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
