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

import com.demo.dto.StudentRequestDTO;
import com.demo.dto.StudentResponseDTO;
import com.demo.dto.StudentUpdateDTO;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * REST controller for handling Student CRUD endpoints.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/student")
@Tag(name = "Student APIs", description = "Operations related to student management")
public class StudentController {

	private final StudentService studentService;

	/**
	 * Retrieves a single student by UUID.
	 *
	 * @param uuid unique public identifier of the student
	 * @return student details
	 * @throws NotFoundException if no student exists with the given UUID
	 */
	@GetMapping
	@Operation(summary = "Get student", description = "Retrieves student with provided uuid")
	@ApiResponse(responseCode = "200", description = "Student retrieved successfully")
	public ResponseEntity<StudentResponseDTO> getStudent(@RequestParam UUID uuid) throws NotFoundException {
		log.info("GET /api/student - uuid={}", uuid);
		return ResponseEntity.ok(studentService.read(uuid));
	}

	/**
	 * Returns a paginated and sorted list of all students.
	 *
	 * @param pageNo   1-based page number
	 * @param pageSize number of records per page
	 * @param sortBy   entity field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return paginated list of students
	 */
	@GetMapping("/getAll")
	@Operation(summary = "Get students", description = "Retrieves all students")
	@ApiResponse(responseCode = "200", description = "All Students retrieved successfully")
	public ResponseEntity<List<StudentResponseDTO>> getStudents(
			@RequestParam(required = false, defaultValue = "1") int pageNo,
			@RequestParam(required = false, defaultValue = "5") int pageSize,
			@RequestParam(required = false, defaultValue = "id") String sortBy,
			@RequestParam(required = false, defaultValue = "asc") String sortDir) {
		log.info("GET /api/student/getAll - pageNo={}, pageSize={}, sortBy={}, sortDir={}", pageNo, pageSize, sortBy,
				sortDir);
		return ResponseEntity.ok(studentService.readAll(pageNo, pageSize, sortBy, sortDir));
	}

	/**
	 * Creates a new student record.
	 *
	 * @param studentRequestDto validated student creation payload
	 * @return created student details with HTTP 201 status
	 * @throws NotFoundException if the referenced department UUID does not exist
	 * @throws ConflictException if roll number already exists in the same standard
	 *                           and division
	 */
	@PostMapping
	@Operation(summary = "Insert student", description = "Insert student based json body")
	@ApiResponse(responseCode = "201", description = "Student inserted successfully")
	public ResponseEntity<StudentResponseDTO> insertStudent(@Valid @RequestBody StudentRequestDTO studentRequestDto)
			throws NotFoundException, ConflictException {
		log.info("POST /api/student - create student");
		return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(studentRequestDto));
	}

	/**
	 * Partially updates an existing student identified by UUID.
	 *
	 * @param uuid             unique public identifier of the student
	 * @param studentUpdateDto partial update payload
	 * @return updated student details
	 * @throws NotFoundException if the student or target department UUID does not
	 *                           exist
	 * @throws ConflictException if updated roll number conflicts with another
	 *                           student
	 */
	@PutMapping
	@Operation(summary = "Update student", description = "Update student with provided uuid")
	@ApiResponse(responseCode = "200", description = "Student updated successfully")
	public ResponseEntity<StudentResponseDTO> updateStudent(@RequestParam UUID uuid,
			@Valid @RequestBody StudentUpdateDTO studentUpdateDto) throws NotFoundException, ConflictException {
		log.info("PUT /api/student - uuid={}", uuid);
		return ResponseEntity.ok(studentService.update(uuid, studentUpdateDto));
	}

	/**
	 * Deletes a student record by UUID.
	 *
	 * @param uuid unique public identifier of the student
	 * @return HTTP 204 No Content response
	 * @throws NotFoundException if no student exists with the given UUID
	 */
	@DeleteMapping
	@Operation(summary = "Delete student", description = "Delete student with provided uuid")
	@ApiResponse(responseCode = "204", description = "Student deleted successfully")
	public ResponseEntity<String> deleteStudent(@RequestParam UUID uuid) throws NotFoundException {
		log.info("DELETE /api/student - uuid={}", uuid);
		studentService.delete(uuid);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Student removed successfully");
	}
}