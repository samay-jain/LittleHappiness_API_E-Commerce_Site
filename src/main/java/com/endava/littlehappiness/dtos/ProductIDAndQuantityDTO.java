package com.endava.littlehappiness.dtos;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class ProductIDAndQuantityDTO {
	
	private long productAgeColorImageId;
	
	private long changedQuantity;

}
