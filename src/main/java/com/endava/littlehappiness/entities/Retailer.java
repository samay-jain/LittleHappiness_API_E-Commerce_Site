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
import lombok.ToString;

/**
 * Represents a retailer, which includes details such as the company name,
 * trademark, GST number, PAN number, and the associated user. A retailer can
 * have multiple products listed in the system, linked to the retailer entity.
 * 
 * The entity is mapped to the "retailer" table in the database.
 * 
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@ToString(exclude = "user")
@Data
public class Retailer extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String companyName;
	private String tradeMark;
	private String gstNumber;
	private String panNo;

	@OneToOne
	@JoinColumn(name = "userId")
	private Users user;

	@OneToMany(mappedBy = "retailer", fetch = FetchType.EAGER)
	private List<Product> products;
}
