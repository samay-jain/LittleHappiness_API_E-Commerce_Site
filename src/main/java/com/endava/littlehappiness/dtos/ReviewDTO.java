package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class ReviewDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private int rating;
	private String comment;
	private OrdersDTO order;
	private ProductAgeColorImageDTO productAgeColorImage;
	private ImagesDTO images;
	private UsersDTO user;
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
