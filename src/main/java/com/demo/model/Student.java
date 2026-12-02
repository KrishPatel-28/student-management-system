package com.demo.model;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA entity representing a student enrolled in a department with an optional
 * address.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Student {

	/** Internal auto-increment primary key. */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** Public immutable UUID exposed via REST APIs. */
	@UuidGenerator
	@Column(nullable = false, updatable = false, unique = true)
	private UUID uuid;

	/** Full name of the student. */
	@Column(nullable = false)
	private String name;

	/** Academic grade/standard (1 to 12). */
	@Column(nullable = false)
	private Integer standard;

	/** Class section/division. */
	@Enumerated(EnumType.STRING)
	private Division division;

	/** Roll number unique within a standard and division. */
	@Column(nullable = false)
	private Long rollNo;

	/** Department to which the student belongs. */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "department_id", nullable = false)
	private Department department;

	/**
	 * Optional residential address; cascaded and removed automatically if unlinked.
	 */
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "address_id")
	private Address address;
}