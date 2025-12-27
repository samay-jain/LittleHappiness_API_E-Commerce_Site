package com.endava.littlehappiness.entities;

import java.util.List;

import com.endava.littlehappiness.enums.IsActiveStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Represents a product category in the system. Categories are used to group
 * products and have an active status.
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@ToString(exclude = "products")
@Data
public class Category extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;

	@Enumerated(EnumType.STRING)
	private IsActiveStatus isActiveStatus;

	@ManyToMany(mappedBy = "categories")
	private List<Product> products;

	public IsActiveStatus getStatus() {
		return isActiveStatus;
	}

	public void setStatus(IsActiveStatus status) {
		this.isActiveStatus = status;
	}
}
