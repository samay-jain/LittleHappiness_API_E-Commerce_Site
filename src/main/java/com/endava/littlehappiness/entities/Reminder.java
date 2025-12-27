package com.endava.littlehappiness.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Represents a reminder set by a user for a specific product. This entity
 * allows a user to create a reminder for a product they are interested in,
 * linked to both the user and the product.
 * 
 * The entity is mapped to the "reminder" table in the database.
 * 
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class Reminder extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne
	@JoinColumn(name = "userId")
	private Users user;

	@ManyToOne
	@JoinColumn(name = "productId")
	private Product product;
}