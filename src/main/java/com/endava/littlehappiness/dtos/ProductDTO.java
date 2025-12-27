package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.enums.Gender;
import com.endava.littlehappiness.enums.IsActiveStatus;

import lombok.Data;


@Component
@Data
public class ProductDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String name;
	private String brand;
	private String description;
	private long minBuyQuantity;
	private long maxBuyQuantity;
	private List<CategoryDTO>categories;
	private List<ReviewDTO>reviews;
	private List<ReminderDTO>reminders;
	private RetailerDTO retailer;
	private List<OrderProductAgeColorImageDTO>orderProducts;
	
	private List<ProductAgeColorImageDTO>productAgeColorImages;
	private Gender gender; 
	private IsActiveStatus isActiveStatus;
	
	
	private LocalDateTime createdOn;
    private Long createdBy;
    private LocalDateTime updatedOn;
    private Long updatedBy;
	
	public Gender getGender() 
	{ 
		return gender; 
	} 
	public void setGender(Gender gender) 
	{ 
		this.gender = gender; 
	} 
	public IsActiveStatus getStatus() 
	{ 
		return isActiveStatus; 
	} 
	public void setStatus(IsActiveStatus status) 
	{ 
		this.isActiveStatus = status; 
	}
}
