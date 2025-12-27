package com.endava.littlehappiness.entities;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.EntityListeners;

import java.time.LocalDateTime;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import lombok.Data;

/**
 * Represents a generic entity with common auditing attributes. This class
 * serves as a base class for entities requiring creation and update tracking.
 */

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Data
public class GenericEntityAttributes {
	private LocalDateTime createdOn;
	private long createdBy;
	private LocalDateTime updatedOn;
	private long updatedBy;
}
