package com.endava.littlehappiness.entities;

import java.util.List;

import com.endava.littlehappiness.enums.Gender;
import com.endava.littlehappiness.enums.IsActiveStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Represents a product in the system, including its details such as name,
 * brand, description, buying quantities, associated categories, and its status.
 * A product can have multiple categories, age group/color image variants, and
 * reminders associated with it. Additionally, it is linked to a retailer and
 * has an active status and gender classification.
 * 
 * The entity is mapped to the "product" table in the database.
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class Product extends GenericEntityAttributes {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(length = 500)
	private String name;
	private String brand;

	@Column(length = 5000)
	private String description;
	private long minBuyQuantity;
	private long maxBuyQuantity;

	@ManyToMany
	@JoinTable(name = "productsCategories", joinColumns = @JoinColumn(name = "productId"), inverseJoinColumns = @JoinColumn(name = "categoryId"))
	private List<Category> categories;

	@OneToMany(mappedBy = "product")
	private List<Reminder> reminders;

	@ManyToOne
	@JoinColumn(name = "retailerId")
	private Retailer retailer;

	@OneToMany(mappedBy = "product", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private List<ProductAgeColorImage> productAgeColorImages;

	@Enumerated(EnumType.STRING)
	private Gender gender;
	@Enumerated(EnumType.STRING)
	private IsActiveStatus isActiveStatus;

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public IsActiveStatus getStatus() {
		return isActiveStatus;
	}

	public void setStatus(IsActiveStatus status) {
		this.isActiveStatus = status;
	}
}
