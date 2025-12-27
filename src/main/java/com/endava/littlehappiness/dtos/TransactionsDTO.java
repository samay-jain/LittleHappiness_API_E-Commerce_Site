package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class TransactionsDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String transactionId;
	private double amount;
	private LocalDateTime dateTime;
	private String modeOfPayment;
	private String transactionType;
	private OrdersDTO order;
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
