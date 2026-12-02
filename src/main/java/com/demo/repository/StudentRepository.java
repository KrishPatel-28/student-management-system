package com.demo.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Division;
import com.demo.model.Student;

/**
 * Spring Data JPA repository for {@link Student} database operations.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

	/**
	 * Checks whether a student already exists with the given standard, division,
	 * and roll number.
	 */
	boolean existsByStandardAndDivisionAndRollNo(Integer standard, Division division, Long rollNo);

	/**
	 * Checks whether another student (excluding the given UUID) has the same
	 * standard, division, and roll number.
	 */
	boolean existsByStandardAndDivisionAndRollNoAndUuidNot(Integer standard, Division division, Long rollNo, UUID uuid);

	/** Retrieves a student by public UUID. */
	Optional<Student> findByUuid(UUID uuid);

	/** Checks whether a student exists for the given public UUID. */
	boolean existsByUuid(UUID uuid);

	/** Deletes a student matching the given public UUID. */
	void deleteByUuid(UUID uuid);
}