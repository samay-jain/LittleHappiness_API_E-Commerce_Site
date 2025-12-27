package com.endava.littlehappiness.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

/**
 * Represents Invoice in the system, which includes details such as Total item
 * price, item discount, platform fees, cgst, sgst, total amount paid and
 * associated entities like orders.
 */

@Entity
@Data
public class Invoice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private float totalItemPrice;
	private float itemDiscount;
	private float platformFees;
	private float cgst;
	private float sgst;
	private float totalAmountPaid;
	private LocalDateTime createdOn = LocalDateTime.now();

	@OneToOne
	@JoinColumn(name = "orderId")
	private Orders order;
}
