package com.endava.littlehappiness.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

/**
 * Represents the relationship between an order and a specific product variant
 * (product with its corresponding age group, color, and image). This entity
 * stores information about the quantity of products ordered and links them to
 * an order and a specific product variant.
 * 
 * The entity is mapped to the "order_product_age_color_image" table in the
 * database.
 */

@Entity
@Data
public class OrderProductAgeColorImage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private long orderQuantity;

	@ManyToOne
	@JoinColumn(name = "orderId")
	private Orders order;

	@ManyToOne
	@JoinColumn(name = "productAgeColorImageId")
	private ProductAgeColorImage productAgeColorImage;
}
