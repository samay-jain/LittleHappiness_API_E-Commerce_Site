package com.endava.littlehappiness.dtos;

import java.io.Serializable;

import org.springframework.stereotype.Component;


import lombok.Data;

@Component
@Data
public class OrderProductAgeColorImageDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private long orderQuantity;
	private OrdersDTO order;
	private ProductAgeColorImageDTO productAgeColorImage;
}
