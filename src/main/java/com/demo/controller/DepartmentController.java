package com.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.dto.DepartmentRequestDTO;
import com.demo.dto.DepartmentResponseDTO;
import com.demo.dto.StudentResponseDTO;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * REST controller for handling Department CRUD and student lookup endpoints.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/department")
@Tag(name = "${swagger.department.tag.name}", description = "${swagger.department.tag.description}")
public class DepartmentController {

	private final DepartmentService departmentService;

	/**
	 * Creates a new department.
	 *
	 * @param departmentRequestDTO validated department payload
	 * @return created department details with HTTP 201 status
	 * @throws ConflictException if a department with the same name already exists
	 */
	@PostMapping
	@Operation(summary = "${swagger.department.post.summary}", description = "${swagger.department.post.description}")
	@ApiResponse(responseCode = "201", description = "${swagger.department.post.response.201}")
	public ResponseEntity<DepartmentResponseDTO> insertDepartment(
			@Valid @RequestBody DepartmentRequestDTO departmentRequestDTO) throws ConflictException {
		log.info("POST /api/department - create department");
		return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.create(departmentRequestDTO));
	}

	/**
	 * Retrieves a department by UUID.
	 *
	 * @param uuid unique public identifier of the department
	 * @return department details
	 * @throws NotFoundException if no department exists with the given UUID
	 */
	@GetMapping
	@Operation(summary = "${swagger.department.get.summary}", description = "${swagger.department.get.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.department.get.response.200}")
	public ResponseEntity<DepartmentResponseDTO> getDepartment(
			@Parameter(description = "${swagger.department.param.uuid}") @RequestParam UUID uuid)
			throws NotFoundException {
		log.info("GET /api/department - uuid={}", uuid);
		return ResponseEntity.ok(departmentService.read(uuid));
	}

	/**
	 * Returns a paginated and sorted list of all departments.
	 *
	 * @param pageNo   1-based page number
	 * @param pageSize number of records per page
	 * @param sortBy   entity field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return paginated list of departments
	 */
	@GetMapping("/getAll")
	@Operation(summary = "${swagger.department.getAll.summary}", description = "${swagger.department.getAll.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.department.getAll.response.200}")
	public ResponseEntity<List<DepartmentResponseDTO>> getDepartments(
			@Parameter(description = "${swagger.department.param.pageNo}") @RequestParam(required = false, defaultValue = "1") int pageNo,
			@Parameter(description = "${swagger.department.param.pageSize}") @RequestParam(required = false, defaultValue = "5") int pageSize,
			@Parameter(description = "${swagger.department.param.sortBy}") @RequestParam(required = false, defaultValue = "id") String sortBy,
			@Parameter(description = "${swagger.department.param.sortDir}") @RequestParam(required = false, defaultValue = "asc") String sortDir) {
		log.info("GET /api/department/getAll - pageNo={}, pageSize={}, sortBy={}, sortDir={}", pageNo, pageSize,
				sortBy, sortDir);
		return ResponseEntity.ok(departmentService.readAll(pageNo, pageSize, sortBy, sortDir));
	}

	/**
	 * Returns a paginated and sorted list of students enrolled in a specific
	 * department.
	 *
	 * @param uuid     unique public identifier of the department
	 * @param pageNo   1-based page number
	 * @param pageSize number of records per page
	 * @param sortBy   student field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return paginated list of students enrolled in the department
	 * @throws NotFoundException if no department exists with the given UUID
	 */
	@GetMapping("/getStudents")
	@Operation(summary = "${swagger.department.getStudents.summary}", description = "${swagger.department.getStudents.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.department.getStudents.response.200}")
	public ResponseEntity<List<StudentResponseDTO>> getStudents(
			@Parameter(description = "${swagger.department.param.uuid}") @RequestParam UUID uuid,
			@Parameter(description = "${swagger.department.param.pageNo}") @RequestParam(required = false, defaultValue = "1") int pageNo,
			@Parameter(description = "${swagger.department.param.pageSize}") @RequestParam(required = false, defaultValue = "5") int pageSize,
			@Parameter(description = "${swagger.department.getStudents.param.sortBy}") @RequestParam(required = false, defaultValue = "id") String sortBy,
			@Parameter(description = "${swagger.department.param.sortDir}") @RequestParam(required = false, defaultValue = "asc") String sortDir)
			throws NotFoundException {
		log.info("GET /api/department/getStudents - uuid={}, pageNo={}, pageSize={}, sortBy={}, sortDir={}", uuid,
				pageNo, pageSize, sortBy, sortDir);
		return ResponseEntity.ok(departmentService.getStudents(uuid, pageNo, pageSize, sortBy, sortDir));
	}

	/**
	 * Updates an existing department by UUID.
	 *
	 * @param uuid                 unique public identifier of the department
	 * @param departmentRequestDTO updated department payload
	 * @return updated department details
	 * @throws NotFoundException if no department exists with the given UUID
	 * @throws ConflictException if another department already uses the requested
	 *                           name
	 */
	@PutMapping
	@Operation(summary = "${swagger.department.put.summary}", description = "${swagger.department.put.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.department.put.response.200}")
	public ResponseEntity<DepartmentResponseDTO> updateDepartment(
			@Parameter(description = "${swagger.department.param.uuid}") @RequestParam UUID uuid,
			@Valid @RequestBody DepartmentRequestDTO departmentRequestDTO) throws NotFoundException, ConflictException {
		log.info("PUT /api/department - uuid={}", uuid);
		return ResponseEntity.ok(departmentService.update(uuid, departmentRequestDTO));
	}

	/**
	 * Deletes a department by UUID.
	 *
	 * @param uuid unique public identifier of the department
	 * @return HTTP 204 No Content response
	 * @throws NotFoundException if no department exists with the given UUID
	 */
	@DeleteMapping
	@Operation(summary = "${swagger.department.delete.summary}", description = "${swagger.department.delete.description}")
	@ApiResponse(responseCode = "204", description = "${swagger.department.delete.response.204}")
	public ResponseEntity<String> deleteDepartment(
			@Parameter(description = "${swagger.department.param.uuid}") @RequestParam UUID uuid)
			throws NotFoundException {
		log.info("DELETE /api/department - uuid={}", uuid);
		departmentService.delete(uuid);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("department deleted successfully");
	}
}