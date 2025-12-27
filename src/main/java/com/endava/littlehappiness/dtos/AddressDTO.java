package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;


import lombok.Data;

@Component
@Data
public class AddressDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String address;
	private String landMark;
	private String city;
	private String state;
	private int pincode;
	private String mobileNo;
	private UsersDTO user;
	
	private List<OrdersDTO>ordersList;
	
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
