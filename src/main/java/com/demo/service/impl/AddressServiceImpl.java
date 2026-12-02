package com.demo.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.dto.AddressRequestDTO;
import com.demo.dto.AddressResponseDTO;
import com.demo.exception.NotFoundException;
import com.demo.locale.MessageByLocaleService;
import com.demo.mapper.AddressMapper;
import com.demo.model.Address;
import com.demo.repository.AddressRepository;
import com.demo.service.AddressService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementation of {@link AddressService} handling address persistence and
 * paginated retrieval.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Slf4j
@AllArgsConstructor
@Service
public class AddressServiceImpl implements AddressService {

	private final AddressRepository addressRepository;
	private final AddressMapper addressMapper;
	private final MessageByLocaleService messageByLocaleService;

	@Override
	public AddressResponseDTO create(AddressRequestDTO addressRequestDTO) {
		log.debug("Creating new address");
		AddressResponseDTO created = addressMapper
				.toDto(addressRepository.save(addressMapper.toEntity(addressRequestDTO)));
		log.info("Address created with uuid={}", created.getUuid());
		return created;
	}

	@Override
	public AddressResponseDTO read(UUID uuid) throws NotFoundException {
		log.debug("Reading address with uuid={}", uuid);
		return addressMapper.toDto(readEntity(uuid));
	}

	@Override
	public Address readEntity(UUID uuid) throws NotFoundException {
		return addressRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Address not found for uuid={}", uuid);
			return new NotFoundException(messageByLocaleService.getMessage("address.not.found", new Object[] { uuid }));
		});
	}

	/**
	 * Fetches a page of addresses using 1-based page indexing converted to 0-based
	 * for Spring Data.
	 */
	@Override
	public List<AddressResponseDTO> readAll(int pageNo, int pageSize, String sortBy, String sortDir) {
		log.debug("Fetching addresses: pageNo={}, pageSize={}, sortBy={}, sortDir={}", pageNo, pageSize, sortBy,
				sortDir);
		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy);
		List<AddressResponseDTO> addresses = addressMapper
				.toDtoList(addressRepository.findAll(PageRequest.of(pageNo - 1, pageSize, sort)).getContent());
		log.info("Fetched {} address(es) for pageNo={}, pageSize={}", addresses.size(), pageNo, pageSize);
		return addresses;
	}

	@Override
	@Transactional
	public AddressResponseDTO update(UUID uuid, AddressRequestDTO addressRequestDTO) throws NotFoundException {
		log.debug("Updating address with uuid={}", uuid);
		Address address = readEntity(uuid);
		// Update fields on the managed entity to preserve internal ID and UUID
		BeanUtils.copyProperties(addressRequestDTO, address);
		AddressResponseDTO updated = addressMapper.toDto(addressRepository.save(address));
		log.info("Address updated with uuid={}", uuid);
		return updated;
	}

	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		log.debug("Deleting address with uuid={}", uuid);
		if (!existsByUuid(uuid)) {
			log.warn("Cannot delete, address not found for uuid={}", uuid);
			throw new NotFoundException(messageByLocaleService.getMessage("address.not.found", new Object[] { uuid }));
		}
		addressRepository.deleteByUuid(uuid);
		log.info("Address deleted with uuid={}", uuid);
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return addressRepository.existsByUuid(uuid);
	}
}