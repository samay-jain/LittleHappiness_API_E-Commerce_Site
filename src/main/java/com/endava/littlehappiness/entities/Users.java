package com.endava.littlehappiness.entities;

import java.time.LocalDateTime;
import java.util.List;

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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

/**
 * Represents a user in the system, which includes personal details such as
 * name, email, mobile number, hashed password, role, and associated entities
 * like retailer, addresses, orders, reminders, cart, and reviews. Additionally,
 * it stores the status of the user and the time-stamps for account creation and
 * updates.
 * 
 * The entity is mapped to the "users" table in the database.
 */

@Entity
@Data
public class Users {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;

	@Column(unique = true)
	private String email;

	@Column(unique = true)
	private String mobileNo;

	private String hashedPassword;

	@Column(nullable = false)
	private String role;

	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
	private Retailer retailer;

	@OneToMany(mappedBy = "user", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private List<Address> addresses;

	@OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
	private List<Orders> orders;

	@OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
	private List<Reminder> reminders;

	@OneToOne(mappedBy = "user", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Cart cart;

	@OneToMany(mappedBy = "user")
	private List<Review> reviews;

	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;

	@Enumerated(EnumType.STRING)
	private IsActiveStatus isActiveStatus;

	public IsActiveStatus getStatus() {
		return isActiveStatus;
	}

	public void setStatus(IsActiveStatus status) {
		this.isActiveStatus = status;
	}

}
