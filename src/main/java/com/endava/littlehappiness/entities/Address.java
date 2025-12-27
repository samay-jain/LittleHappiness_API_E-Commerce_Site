package com.endava.littlehappiness.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Represents an address entity in the system. This entity stores user address
 * details and is associated with user and orders.
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
@ToString(exclude = {"user", "ordersList"})

public class Address extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String address;
	private String landMark;
	private String city;
	private String state;
	private int pincode;
	private String mobileNo;

	@ManyToOne
	@JoinColumn(name = "userId")
	private Users user;

	@OneToMany(mappedBy = "address")
	private List<Orders> ordersList;
}
