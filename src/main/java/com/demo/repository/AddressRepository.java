package com.demo.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Address;

/**
 * Spring Data JPA repository for {@link Address} database operations.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public interface AddressRepository extends JpaRepository<Address, Long> {

	/** Checks whether an address exists for the given public UUID. */
	boolean existsByUuid(UUID uuid);

	/** Retrieves an address by public UUID. */
	Optional<Address> findByUuid(UUID uuid);

	/** Deletes an address matching the given public UUID. */
	void deleteByUuid(UUID uuid);
}