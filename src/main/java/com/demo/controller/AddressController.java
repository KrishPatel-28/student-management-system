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

import com.demo.dto.AddressRequestDTO;
import com.demo.dto.AddressResponseDTO;
import com.demo.exception.NotFoundException;
import com.demo.service.AddressService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * REST controller for handling Address CRUD endpoints.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/address")
@Tag(name = "${swagger.address.tag.name}", description = "${swagger.address.tag.description}")
public class AddressController {

	private final AddressService addressService;

	/**
	 * Creates a new address record.
	 *
	 * @param addressRequestDTO validated address payload
	 * @return created address details with HTTP 201 status
	 */
	@PostMapping
	@Operation(summary = "${swagger.address.post.summary}", description = "${swagger.address.post.description}")
	@ApiResponse(responseCode = "201", description = "${swagger.address.post.response.201}")
	public ResponseEntity<AddressResponseDTO> insertAddress(@Valid @RequestBody AddressRequestDTO addressRequestDTO) {
		log.info("POST /api/address - create address");
		return ResponseEntity.status(HttpStatus.CREATED).body(addressService.create(addressRequestDTO));
	}

	/**
	 * Retrieves an address by UUID.
	 *
	 * @param uuid unique public identifier of the address
	 * @return address details
	 * @throws NotFoundException if no address exists with the given UUID
	 */
	@GetMapping
	@Operation(summary = "${swagger.address.get.summary}", description = "${swagger.address.get.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.address.get.response.200}")
	public ResponseEntity<AddressResponseDTO> getAddress(
			@Parameter(description = "${swagger.address.param.uuid}") @RequestParam UUID uuid)
			throws NotFoundException {
		log.info("GET /api/address - uuid={}", uuid);
		return ResponseEntity.ok(addressService.read(uuid));
	}

	/**
	 * Returns a paginated and sorted list of all addresses.
	 *
	 * @param pageNo   1-based page number
	 * @param pageSize number of records per page
	 * @param sortBy   entity field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return paginated list of addresses
	 */
	@GetMapping("/getAll")
	@Operation(summary = "${swagger.address.getAll.summary}", description = "${swagger.address.getAll.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.address.getAll.response.200}")
	public ResponseEntity<List<AddressResponseDTO>> getAllAddress(
			@Parameter(description = "${swagger.address.param.pageNo}") @RequestParam(required = false, defaultValue = "1") int pageNo,
			@Parameter(description = "${swagger.address.param.pageSize}") @RequestParam(required = false, defaultValue = "5") int pageSize,
			@Parameter(description = "${swagger.address.param.sortBy}") @RequestParam(required = false, defaultValue = "id") String sortBy,
			@Parameter(description = "${swagger.address.param.sortDir}") @RequestParam(required = false, defaultValue = "asc") String sortDir) {
		log.info("GET /api/address/getAll - pageNo={}, pageSize={}, sortBy={}, sortDir={}", pageNo, pageSize, sortBy,
				sortDir);
		return ResponseEntity.ok(addressService.readAll(pageNo, pageSize, sortBy, sortDir));
	}

	/**
	 * Updates an existing address by UUID.
	 *
	 * @param uuid              unique public identifier of the address
	 * @param addressRequestDTO validated updated address payload
	 * @return updated address details
	 * @throws NotFoundException if no address exists with the given UUID
	 */
	@PutMapping
	@Operation(summary = "${swagger.address.put.summary}", description = "${swagger.address.put.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.address.put.response.200}")
	public ResponseEntity<AddressResponseDTO> updateAddress(
			@Parameter(description = "${swagger.address.param.uuid}") @RequestParam UUID uuid,
			@Valid @RequestBody AddressRequestDTO addressRequestDTO) throws NotFoundException {
		log.info("PUT /api/address - uuid={}", uuid);
		return ResponseEntity.ok(addressService.update(uuid, addressRequestDTO));
	}

	/**
	 * Deletes an address by UUID.
	 *
	 * @param uuid unique public identifier of the address
	 * @return HTTP 204 No Content response
	 * @throws NotFoundException if no address exists with the given UUID
	 */
	@DeleteMapping
	@Operation(summary = "${swagger.address.delete.summary}", description = "${swagger.address.delete.description}")
	@ApiResponse(responseCode = "204", description = "${swagger.address.delete.response.204}")
	public ResponseEntity<String> deleteAddress(
			@Parameter(description = "${swagger.address.param.uuid}") @RequestParam UUID uuid)
			throws NotFoundException {
		log.info("DELETE /api/address - uuid={}", uuid);
		addressService.delete(uuid);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Address deleted");
	}
}