package com.demo.service;

import java.util.List;
import java.util.UUID;

import com.demo.dto.AddressRequestDTO;
import com.demo.dto.AddressResponseDTO;
import com.demo.exception.NotFoundException;
import com.demo.model.Address;

/**
 * Service interface defining business operations for Address management.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public interface AddressService {

	/** Creates and persists a new address. */
	public AddressResponseDTO create(AddressRequestDTO addressRequestDTO);

	/** Retrieves an address response DTO by public UUID. */
	public AddressResponseDTO read(UUID uuid) throws NotFoundException;

	/**
	 * Retrieves the managed Address entity by public UUID for internal operations.
	 */
	public Address readEntity(UUID uuid) throws NotFoundException;

	/**
	 * Retrieves a paginated and sorted list of addresses.
	 *
	 * @param pageNo   1-based page number
	 * @param pageSize number of records per page
	 * @param sortBy   address field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return addresses on the requested page
	 */
	public List<AddressResponseDTO> readAll(int pageNo, int pageSize, String sortBy, String sortDir);

	/** Updates an existing address by public UUID. */
	public AddressResponseDTO update(UUID uuid, AddressRequestDTO addressRequestDTO) throws NotFoundException;

	/** Deletes an address by public UUID. */
	public void delete(UUID uuid) throws NotFoundException;

	/** Checks whether an address exists for the given public UUID. */
	public boolean existsByUuid(UUID uuid);
}