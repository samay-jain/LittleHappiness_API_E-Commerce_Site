package com.endava.littlehappiness.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Represents an offer or discount in the system. This entity stores details
 * about various discounts and their applicability to orders.
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class Offers extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String discountName;
	private String discountType;
	private String discountValue;
	private String minOrderValue;
	private boolean isActive;

	@OneToMany(mappedBy = "offer")
	private List<Orders> orders;
}
