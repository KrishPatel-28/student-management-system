package com.demo.service;

import java.util.List;
import java.util.UUID;

import com.demo.dto.DepartmentRequestDTO;
import com.demo.dto.DepartmentResponseDTO;
import com.demo.dto.StudentResponseDTO;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.model.Department;

/**
 * Service interface defining business operations for Department management.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public interface DepartmentService {

	/** Creates and persists a new department. */
	public DepartmentResponseDTO create(DepartmentRequestDTO departmentRequestDTO) throws ConflictException;

	/** Retrieves a department response DTO by public UUID. */
	public DepartmentResponseDTO read(UUID uuid) throws NotFoundException;

	/**
	 * Retrieves the managed Department entity by public UUID for internal
	 * operations.
	 */
	public Department readEntity(UUID uuid) throws NotFoundException;

	/**
	 * Retrieves a paginated and sorted list of departments.
	 *
	 * @param pageNo   1-based page number
	 * @param pageSize number of records per page
	 * @param sortBy   department field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return departments on the requested page
	 */
	public List<DepartmentResponseDTO> readAll(int pageNo, int pageSize, String sortBy, String sortDir);

	/**
	 * Retrieves a paginated and sorted list of students enrolled in the specified
	 * department.
	 *
	 * @param uuid     public UUID of the department
	 * @param pageNo   1-based page number
	 * @param pageSize number of records per page
	 * @param sortBy   student field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return students of the department on the requested page
	 * @throws NotFoundException if no department exists with the given UUID
	 */
	public List<StudentResponseDTO> getStudents(UUID uuid, int pageNo, int pageSize, String sortBy, String sortDir)
			throws NotFoundException;

	/** Updates an existing department by public UUID. */
	public DepartmentResponseDTO update(UUID uuid, DepartmentRequestDTO departmentRequestDTO)
			throws NotFoundException, ConflictException;

	/** Deletes a department by public UUID. */
	public void delete(UUID uuid) throws NotFoundException;

	/** Checks whether a department exists for the given public UUID. */
	public boolean existsByUuid(UUID uuid);
}