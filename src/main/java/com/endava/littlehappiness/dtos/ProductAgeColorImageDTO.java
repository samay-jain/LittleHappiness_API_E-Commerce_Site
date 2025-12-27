package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.enums.IsActiveStatus;

import lombok.Data;

@Component
@Data
public class ProductAgeColorImageDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private ProductDTO product;
	private AgeDTO age;
	private ColorsDTO colors;
	private long quantity;
	private double price;
	private IsActiveStatus isActiveStatus;
	
	public IsActiveStatus getStatus() 
	{ 
		return isActiveStatus; 
	} 
	public void setStatus(IsActiveStatus status) 
	{ 
		this.isActiveStatus = status; 
	} 
	
	private List<OrderProductAgeColorImageDTO>orderProductAgeColors;
	private ImagesDTO image;
	private List<ReviewDTO>reviews;
}
