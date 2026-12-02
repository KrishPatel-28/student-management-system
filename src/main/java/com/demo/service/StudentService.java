package com.demo.service;

import java.util.List;
import java.util.UUID;

import com.demo.dto.StudentRequestDTO;
import com.demo.dto.StudentResponseDTO;
import com.demo.dto.StudentUpdateDTO;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.model.Student;

/**
 * Service interface defining business operations for Student management.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public interface StudentService {

	/** Creates and persists a new student. */
	public StudentResponseDTO create(StudentRequestDTO studentRequestDTO) throws NotFoundException, ConflictException;

	/** Retrieves a student response DTO by public UUID. */
	public StudentResponseDTO read(UUID uuid) throws NotFoundException;

	/**
	 * Retrieves the managed Student entity by public UUID for internal operations.
	 */
	Student readEntity(UUID uuid) throws NotFoundException;

	/** Retrieves a paginated and sorted list of students. */
	public List<StudentResponseDTO> readAll(int pageNo, int pageSize, String sortBy, String sortDir);

	/** Partially updates an existing student by public UUID. */
	public StudentResponseDTO update(UUID uuid, StudentUpdateDTO studentUpdateDto)
			throws NotFoundException, ConflictException;

	/** Deletes a student by public UUID. */
	public void delete(UUID uuid) throws NotFoundException;

	/** Checks whether a student exists for the given public UUID. */
	public boolean existsByUuid(UUID uuid);
}