package com.endava.littlehappiness.entities;

import java.time.LocalDateTime;
import java.util.List;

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
import lombok.EqualsAndHashCode;

/**
 * Represents an order placed by a user, which includes details such as the
 * order date, total amount, associated user, applied offer, reviews,
 * transactions, order items (product variants), and shipping address. This
 * entity is mapped to the "orders" table in the database.
 * 
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class Orders extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private LocalDateTime dateAndTime;
	private double totalAmount;

	@ManyToOne
	@JoinColumn(name = "userId")
	private Users user;

	@ManyToOne
	@JoinColumn(name = "offerId")
	private Offers offer;

	@OneToMany(mappedBy = "order", fetch = FetchType.EAGER)
	private List<Review> review;

	@OneToMany(mappedBy = "order", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private List<Transactions> transactions;

	@OneToMany(mappedBy = "order", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private List<OrderProductAgeColorImage> orderProducts;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "addressId")
	private Address address;

	@OneToOne(mappedBy = "order", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Invoice invoice;
}
