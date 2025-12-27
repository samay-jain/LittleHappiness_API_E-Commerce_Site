package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class CartItemsDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private long orderQuantity;
	private CartDTO cart;
	private ProductAgeColorImageDTO productAgeColorImage;
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
