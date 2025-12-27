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
 * Represents an item in a shopping cart. This entity stores the details of a
 * product added to a cart along with the quantity.
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class CartItems extends GenericEntityAttributes {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private long orderQuantity;

	@ManyToOne
	@JoinColumn(name = "cartId")
	private Cart cart;

	@ManyToOne
	@JoinColumn(name = "productAgeColorImageId")
	private ProductAgeColorImage productAgeColorImage;
}
