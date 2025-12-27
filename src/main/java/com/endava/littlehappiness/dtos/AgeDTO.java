package com.endava.littlehappiness.dtos;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class AgeDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;
	private String ageGroup;
	private List<ProductDTO> products;
	private List<ProductAgeColorImageDTO>productAgeColorImages;
}
