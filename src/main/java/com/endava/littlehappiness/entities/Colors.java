package com.endava.littlehappiness.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.ToString;

/**
 * Represents a color entity in the system. This entity defines available colors
 * and is associated with product age-color images.
 */

@Entity
@Data
@ToString(exclude = "productAgeColorImages")
public class Colors {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(unique = true, nullable = false)
	private String color;

	@OneToMany(mappedBy = "colors")
	private List<ProductAgeColorImage> productAgeColorImages;
}
