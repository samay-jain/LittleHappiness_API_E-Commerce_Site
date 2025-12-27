package com.endava.littlehappiness.entities;

import java.util.List;

import com.endava.littlehappiness.enums.IsActiveStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.ToString;

/**
 * Represents a product variant, which is defined by its associated product, age
 * group, color, and image. This entity also stores the quantity, price, and
 * active status for the product variant. It is linked to orders and reviews,
 * and includes an image of the variant.
 * 
 * The entity is mapped to the "product_age_color_image" table in the database.
 * 
 */

@Entity
@Data
@ToString(exclude = "product")
public class ProductAgeColorImage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne
	@JoinColumn(name = "productId")
	private Product product;

	@ManyToOne
	@JoinColumn(name = "ageId")
	private Age age;

	@ManyToOne
	@JoinColumn(name = "colorId")
	private Colors colors;
	private long quantity;
	private double price;
	private IsActiveStatus isActiveStatus;

	public IsActiveStatus getStatus() {
		return isActiveStatus;
	}

	public void setStatus(IsActiveStatus status) {
		this.isActiveStatus = status;
	}

	@OneToMany(mappedBy = "productAgeColorImage")
	private List<OrderProductAgeColorImage> orderProductAgeColors;

	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinColumn(name = "imageId")
	private Images image;

	@OneToMany(mappedBy = "productAgeColorImage")
	private List<Review> reviews;

}
