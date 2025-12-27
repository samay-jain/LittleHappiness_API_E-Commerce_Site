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
 * Represents an age group entity in the system. This entity defines different
 * age groups and is associated with productAgeColorImages.
 */

@Entity
@Data
@ToString(exclude = "productAgeColorImages")
public class Age {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(unique = true)
	private String ageGroup;

	@OneToMany(mappedBy = "age")
	private List<ProductAgeColorImage> productAgeColorImages;
}
