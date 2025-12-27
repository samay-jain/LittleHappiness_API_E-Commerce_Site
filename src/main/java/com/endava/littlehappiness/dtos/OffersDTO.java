package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class OffersDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String discountName;
	private String discountType;
	private String discountValue;
	private String minOrderValue;
	private boolean isActive;
	private List<OrdersDTO>orders;
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
