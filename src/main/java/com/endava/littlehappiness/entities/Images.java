package com.endava.littlehappiness.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Represents an image entity in the system. This entity stores image data and
 * is associated with reviews and product age-color images.
 */

@Entity
@EqualsAndHashCode(callSuper = false)
@Data
@ToString(exclude = "productAgeColorImage")
public class Images extends GenericEntityAttributes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	private String type;

	@Lob
	private byte[] image;

	@ManyToOne
	@JoinColumn(name = "reviewId")
	private Review review;

	@OneToOne(mappedBy = "image")
	private ProductAgeColorImage productAgeColorImage;
}
