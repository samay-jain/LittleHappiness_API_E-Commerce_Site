package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;


import lombok.Data;

@Component
@Data
public class ImagesDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String name;
    private String type;
	
	private byte[] image;
	private ReviewDTO review;
	private ProductDTO product;
	private ProductAgeColorImageDTO productAgeColorImage;
	
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
}
