package com.demo.model;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA entity representing a postal address.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Address {

	/** Internal auto-increment primary key. */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** Public immutable UUID exposed via REST APIs. */
	@UuidGenerator
	@Column(nullable = false, updatable = false, unique = true)
	private UUID uuid;

	/** Street address line. */
	@Column(nullable = false)
	private String street;

	/** City name. */
	@Column(nullable = false)
	private String city;

	/** State or province name. */
	@Column(nullable = false)
	private String state;

	/** 6-digit postal pincode. */
	@Column(nullable = false)
	private String pincode;

	/** Country name. */
	@Column(nullable = false)
	private String country;

	/**
	 * Formats the address into a single comma-separated string.
	 *
	 * @return formatted address string
	 */
	@Override
	public String toString() {
		return street + ", " + city + ", " + state + "-" + pincode + ", " + country;
	}
}