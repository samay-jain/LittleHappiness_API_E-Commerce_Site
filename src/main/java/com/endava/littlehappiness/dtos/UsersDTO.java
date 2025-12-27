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
public class UsersDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String name;
	private String email;
	private String mobileNo;
	private String hashedPassword;
	private String role;
	private RetailerDTO retailer;
	private List<AddressDTO>addresses;
	private List<OrdersDTO>orders;
	private List<ReminderDTO>reminders;
	private CartDTO cart;
	
	private List<ReviewDTO>reviews;
	
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
	
	@Enumerated(EnumType.STRING)
	private IsActiveStatus status;
	
	public IsActiveStatus getStatus() 
	{ 
		return status; 
	} 
	public void setStatus(IsActiveStatus status) 
	{ 
		this.status = status; 
	} 
}
