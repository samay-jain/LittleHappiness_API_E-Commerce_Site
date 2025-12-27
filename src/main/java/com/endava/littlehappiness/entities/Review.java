package com.endava.littlehappiness.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Represents a review left by a user for a specific product variant in an
 * order. The review includes a rating, comment, and can be associated with an
 * image. Each review is linked to an order, a product variant (defined by age
 * group, color, and image), and the user who created it.
 * 
 * The entity is mapped to the "review" table in the database.
 * 
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class Review extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private int rating;

	@Column(length = 1000)
	private String comment;

	@ManyToOne
	@JoinColumn(name = "orderId")
	private Orders order;

	@ManyToOne
	@JoinColumn(name = "productAgeColorImageId")
	private ProductAgeColorImage productAgeColorImage;

	@OneToOne(mappedBy = "review", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private Images images;

	@ManyToOne
	@JoinColumn(name = "userId")
	private Users user;
}
