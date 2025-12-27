package com.endava.littlehappiness.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Represents a transaction associated with an order, including details such as
 * the transaction ID, amount, date and time, mode of payment, and transaction
 * type. Each transaction is linked to an order in the system.
 * 
 * The entity is mapped to the "transactions" table in the database.
 * 
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
public class Transactions extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(unique = true)
	private String transactionId;
	private double amount;
	private LocalDateTime dateTime;
	private String modeOfPayment;
	private String transactionType;

	@ManyToOne
	@JoinColumn(name = "orderId")
	private Orders order;
}
