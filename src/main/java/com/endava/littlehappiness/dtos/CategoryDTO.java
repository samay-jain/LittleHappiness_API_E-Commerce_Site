package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.enums.IsActiveStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Component
@Data
public class CategoryDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String name;
	private List<ProductDTO>products;
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
	
	@Enumerated(EnumType.STRING)
	private IsActiveStatus isActiveStatus;
	
	public IsActiveStatus getStatus() 
	{ 
		return isActiveStatus; 
	} 
	public void setStatus(IsActiveStatus status) 
	{ 
		this.isActiveStatus = status; 
	}
}
