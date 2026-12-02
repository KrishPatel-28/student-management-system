package com.demo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA entity representing an academic department.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Department {

	/** Internal auto-increment primary key. */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** Public immutable UUID exposed via REST APIs. */
	@UuidGenerator
	@Column(nullable = false, updatable = false, unique = true)
	private UUID uuid;

	/** Name of the department. */
	@Column(nullable = false)
	private String name;

	/** Students enrolled under this department. */
	@OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
	private List<Student> students = new ArrayList<>();
}