package com.demo.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.demo.model.Department;
import com.demo.model.Student;

/**
 * Spring Data JPA repository for {@link Department} database operations.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public interface DepartmentRepository extends JpaRepository<Department, Long> {

	/** Checks whether a department exists by internal primary key. */
	boolean existsById(Long id);

	/** Retrieves a department by public UUID. */
	Optional<Department> findByUuid(UUID uuid);

	/** Checks whether a department exists for the given public UUID. */
	boolean existsByUuid(UUID uuid);

	/** Checks whether a department already exists with the given name. */
	boolean existsByName(String name);

	/**
	 * Checks whether another department (excluding the given UUID) uses the given
	 * name.
	 */
	boolean existsByNameAndUuidNot(String name, UUID uuid);

	/** Deletes a department matching the given public UUID. */
	void deleteByUuid(UUID uuid);

	/**
	 * Fetches a page of students enrolled under the specified department UUID, with
	 * department and address eagerly loaded (both are to-one associations, so
	 * pagination stays in the database).
	 */
	@EntityGraph(attributePaths = { "department", "address" })
	@Query("SELECT s FROM Student s WHERE s.department.uuid = :uuid")
	Page<Student> findStudentsByDepartmentUuid(UUID uuid, Pageable pageable);
}