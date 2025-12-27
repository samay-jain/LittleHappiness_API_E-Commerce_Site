package com.endava.littlehappiness.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Represents a shopping cart entity in the system. This entity stores cart
 * details for a user and contains a list of cart items.
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class Cart extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@OneToOne
	@JoinColumn(name = "userId")
	private Users user;

	@OneToMany(mappedBy = "cart", fetch = FetchType.EAGER)
	private List<CartItems> cartItems;
}
